package org.vaadin.example.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vaadin.example.entity.ErrorCode;
import org.vaadin.example.enums.Status;

import java.util.List;

public interface ErrorCodeRepository extends JpaRepository<ErrorCode,Long> {
    List<ErrorCode> findByStatus(Status status);
}
