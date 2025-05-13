package com.example.webcvtemplate.repository;

import com.example.webcvtemplate.entity.CVTemplate;
import com.example.webcvtemplate.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CVTemplateRepository extends JpaRepository<CVTemplate, Long> {
    Optional<CVTemplate> findByUser_UserCode(String userCode);
}
