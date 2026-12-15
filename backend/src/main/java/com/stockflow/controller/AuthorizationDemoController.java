package com.stockflow.controller;

import org.springframework.context.annotation.Profile;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@Profile("demo")
public class AuthorizationDemoController {

    @GetMapping("/api/admin/check")
    public Map<String, Object> adminCheck() {
        return Map.of(
                "authorized", true,
                "area", "admin");
    }

    @GetMapping("/api/manager/check")
    public Map<String, Object> managerCheck() {
        return Map.of(
                "authorized", true,
                "area", "manager");
    }

    @GetMapping("/api/stores/{storeId}/access")
    @PreAuthorize(
        "@storeAuthorization.canAccess(authentication, #storeId)")
    public Map<String, Object> storeCheck(
            @PathVariable Long storeId) {

        return Map.of(
                "authorized", true,
                "storeId", storeId);
    }
}
