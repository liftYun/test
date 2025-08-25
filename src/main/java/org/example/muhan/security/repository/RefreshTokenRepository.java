package org.example.muhan.security.repository;

import org.example.muhan.security.entity.RefreshTokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokenEntity, Long> {

    /**
     * 주어진 username 으로 저장된 RefreshToken 엔티티를 조회합니다.
     */
    Optional<RefreshTokenEntity> findByUsername(String username);

    /**
     * 주어진 username 으로 저장된 RefreshToken 레코드를 삭제합니다.
     */
    void deleteByUsername(String username);
}
