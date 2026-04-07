package com.asds.common; // 폴더 위치에 맞게 수정

import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Getter
@MappedSuperclass // 1. 다른 엔티티들이 이 클래스를 상속받을 때 필드(createdAt, updatedAt)를 컬럼으로 인식하게 함
@EntityListeners(AuditingEntityListener.class) // 2. 엔티티가 생성/수정될 때 시간을 자동으로 기록하는 리스너
public abstract class BaseTimeEntity {

    @CreatedDate // 생성 시 시간 자동 저장
    private LocalDateTime createdAt;

    @LastModifiedDate // 수정 시 시간 자동 저장
    private LocalDateTime updatedAt;
}