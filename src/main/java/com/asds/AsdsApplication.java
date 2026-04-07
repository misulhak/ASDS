package com.asds;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing // 1. JPA Auditing 활성화 (시간 자동 기록)
@SpringBootApplication
public class AsdsApplication { // 2. 관례에 따라 클래스명 첫 글자 대문자로 변경 제안
    public static void main(String[] args) {
        SpringApplication.run(AsdsApplication.class, args);
    }
}