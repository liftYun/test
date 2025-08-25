package org.example.muhan.security.entity;

import jakarta.persistence.*;
import jdk.jshell.Snippet;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/**
 * 사용자별 Refresh Token 을 저장하는 JPA 엔티티
 */
@Entity
@Table(name = "refresh_tokens",
        indexes = @Index(columnList = "username", name = "idx_refresh_token_username"))
@Getter
@Setter
@NoArgsConstructor
public class RefreshTokenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    /** 로그인한 사용자의 고유 아이디 (username) */
    @Column(nullable = false, unique = true, length = 100)
    private String username;

//    @Column(nullable = false, unique = true, length = 450)
    private String uuid;

    /** JWT Refresh Token 자체 문자열 */
    @Column(nullable = false, length = 512)
    private String token;

    private Date expiresAt;

    public RefreshTokenEntity(String username, String token) {
        this.username = username;
        this.token = token;
    }
}
