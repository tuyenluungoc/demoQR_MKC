package com.example.webcvtemplate.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "product")
public class Product {
    @Id

    @Column(name = "product_code", length = 10, nullable = false)
    String productCode;

    @Column(name = "name", nullable = false)
    String name;

    @Column(name = "description", columnDefinition = "TEXT")
    String description;

    @Column(name = "image")
    String image;

    @Column(name = "price", nullable = false)
    BigDecimal price;

    @Column(name = "quantity", nullable = false)
    Long quantity;

    @Column(name = "unit")
    String unit;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_code", nullable = false)
    Category category;

    @ManyToOne(fetch = FetchType.EAGER) // Đổi sang EAGER để tự động tải dữ liệu
    @JoinColumn(name = "created_by")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    User createdBy;

    @ManyToOne(fetch = FetchType.EAGER) // Đổi sang EAGER để tự động tải dữ liệu
    @JoinColumn(name = "updated_by")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    User updatedBy;

    @Column(name = "created_at", updatable = false) // Đảm bảo không tự động cập nhật
    LocalDateTime createdAt;

    @Column(name = "updated_at")
    LocalDateTime updatedAt;
}
