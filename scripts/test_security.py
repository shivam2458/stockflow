import json
import os
import sys
import urllib.request
import urllib.error

BASE_URL = "http://127.0.0.1:8080"
PASSWORD = os.environ["DEMO_PASSWORD"]

passed = 0
failed = 0


def request(path, method="GET", data=None, token=None):
    headers = {}

    if data is not None:
        headers["Content-Type"] = "application/json"
        data = json.dumps(data).encode()

    if token:
        headers["Authorization"] = f"Bearer {token}"

    req = urllib.request.Request(
        BASE_URL + path,
        data=data,
        headers=headers,
        method=method
    )

    try:
        with urllib.request.urlopen(req, timeout=10) as response:
            return response.status, response.read().decode()
    except urllib.error.HTTPError as error:
        return error.code, error.read().decode()


def check(name, actual, expected):
    global passed, failed

    if actual == expected:
        passed += 1
        print(f"PASS: {name} ({actual})")
    else:
        failed += 1
        print(
            f"FAIL: {name} "
            f"(expected {expected}, received {actual})"
        )


def login(role):
    status, body = request(
        "/api/auth/login",
        method="POST",
        data={
            "email": f"{role}@stockflow.demo",
            "password": PASSWORD
        }
    )

    check(f"{role} login", status, 200)

    if status != 200:
        sys.exit(1)

    return json.loads(body)["accessToken"]


print("\n===== AUTHENTICATION TESTS =====")

admin = login("admin")
manager = login("manager")
employee = login("employee")

check(
    "Public health endpoint",
    request("/actuator/health")[0],
    200
)

check(
    "Unauthenticated profile request",
    request("/api/auth/me")[0],
    401
)

check(
    "Invalid JWT rejected",
    request("/api/auth/me", token="invalid-token")[0],
    401
)

check(
    "Incorrect password rejected",
    request(
        "/api/auth/login",
        method="POST",
        data={
            "email": "admin@stockflow.demo",
            "password": "incorrect-password"
        }
    )[0],
    401
)

check(
    "Empty login request rejected",
    request(
        "/api/auth/login",
        method="POST",
        data={"email": "", "password": ""}
    )[0],
    400
)

parts = admin.split(".")
parts[2] = (
    ("A" if parts[2][0] != "A" else "B")
    + parts[2][1:]
)

check(
    "Tampered JWT rejected",
    request(
        "/api/auth/me",
        token=".".join(parts)
    )[0],
    401
)

print("\n===== ROLE AUTHORIZATION TESTS =====")

for role, token in [
    ("Admin", admin),
    ("Manager", manager),
    ("Employee", employee)
]:
    check(
        f"{role} profile",
        request("/api/auth/me", token=token)[0],
        200
    )

    check(
        f"{role} admin access",
        request("/api/admin/check", token=token)[0],
        200 if role == "Admin" else 403
    )

    check(
        f"{role} manager access",
        request("/api/manager/check", token=token)[0],
        403 if role == "Employee" else 200
    )

print("\n===== STORE AUTHORIZATION TESTS =====")

downtown = os.environ["DOWNTOWN_ID"]
westside = os.environ["WESTSIDE_ID"]

for role, token in [
    ("Admin", admin),
    ("Manager", manager),
    ("Employee", employee)
]:
    check(
        f"{role} Downtown access",
        request(
            f"/api/stores/{downtown}/access",
            token=token
        )[0],
        200
    )

    check(
        f"{role} Westside access",
        request(
            f"/api/stores/{westside}/access",
            token=token
        )[0],
        200 if role == "Admin" else 403
    )

print("\n===== SECURITY TEST SUMMARY =====")
print(f"Total:  {passed + failed}")
print(f"Passed: {passed}")
print(f"Failed: {failed}")

if failed:
    print("SECURITY TESTS FAILED")
    sys.exit(1)

print("ALL SECURITY TESTS PASSED")
