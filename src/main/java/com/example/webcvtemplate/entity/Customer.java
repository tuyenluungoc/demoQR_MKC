package com.example.webcvtemplate.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

// Entity for Customer
@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @Column(name = "customer_code", nullable = false)
    private String customerCode;

    @Column(name = "name")
    private String name; // Cho phép null

    @Column(name = "email", unique = true)
    private String email; // Cho phép null

    @Column(name = "phone")
    private String phone; // Cho phép null

    @Column(name = "address")
    private String address; // Cho phép null

    @Column(name = "point", columnDefinition = "int default 0")
    private Integer point = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
