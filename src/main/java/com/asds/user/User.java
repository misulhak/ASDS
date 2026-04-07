package com.asds.user; // 패키지 경로는 구조에 맞게 조정하세요!

import com.asds.common.BaseTimeEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // 무분별한 객체 생성 방지
@AllArgsConstructor
@Builder
public class User extends BaseTimeEntity { // 1. BaseTimeEntity 상속

    @Id
    @Column(length = 36) // 2. 스키마 설계에 따라 VARCHAR(36) UUID 사용
    @Builder.Default
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash") // 3. 스키마의 password_hash와 매핑
    private String passwordHash;

    @Column(nullable = false, unique = true, length = 12)
    private String nickname; // username 대신 스키마의 nickname 사용

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private Role role = Role.USER;

    @Column(name = "token_balance", nullable = false)
    @Builder.Default
    private Integer tokenBalance = 3; // 4. token_balance 필드명 일치 (기본값 3개)

    public enum Role {
        USER, ADMIN
    }
}