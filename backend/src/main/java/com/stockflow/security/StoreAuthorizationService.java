package com.stockflow.security;

import com.stockflow.entity.User;
import com.stockflow.enums.Role;
import com.stockflow.repository.UserRepository;
import com.stockflow.repository.StoreRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("storeAuthorization")
public class StoreAuthorizationService {

    private final UserRepository userRepository;
    private final StoreRepository storeRepository;

    public StoreAuthorizationService(
            UserRepository userRepository,
            StoreRepository storeRepository) {

        this.userRepository = userRepository;
        this.storeRepository = storeRepository;
    }

    @Transactional(readOnly = true)
    public boolean canAccess(
            Authentication authentication,
            Long storeId) {

        if (authentication == null ||
                !authentication.isAuthenticated() ||
                storeId == null) {
            return false;
        }

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElse(null);

        if (user == null || !user.isActive()) {
            return false;
        }

        if (!storeRepository.existsById(storeId)) {
            return false;
        }

        if (user.getRole() == Role.ADMIN) {
            return true;
        }

        return user.getStores()
                .stream()
                .anyMatch(store ->
                    storeId.equals(store.getId()));
    }
}
