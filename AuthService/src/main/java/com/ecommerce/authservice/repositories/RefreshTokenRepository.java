package com.ecommerce.authservice.repositories;

import com.ecommerce.authservice.entities.RefreshToken;
import com.ecommerce.authservice.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    void deleteByUser(User user);
}
