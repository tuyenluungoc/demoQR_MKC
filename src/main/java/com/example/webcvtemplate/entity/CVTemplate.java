package com.example.webcvtemplate.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "cv_templates")
public class CVTemplate {

    @Id
    @Column(name = "cv_code", length = 10, nullable = false)
    private String cvCode = "cv" + String.format("%05d", (int)(Math.random() * 100000));

    @Column(name = "file_path", nullable = false)
    String filePath; // Đường dẫn lưu file PDF

    @Column(name = "saved_at", nullable = false, updatable = false)
    LocalDateTime createdAt; // Thời điểm lưu tệp

    @Column(name = "updated_at")
    LocalDateTime updatedAt; // Thời điểm sửa tệp

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_code", referencedColumnName = "user_code", nullable = false)
    private User user; // Liên kết với User

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
