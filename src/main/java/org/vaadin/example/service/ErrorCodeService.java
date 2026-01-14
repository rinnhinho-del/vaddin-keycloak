package org.vaadin.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.vaadin.example.entity.ErrorCode;
import org.vaadin.example.enums.Status;
import org.vaadin.example.repo.ErrorCodeRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ErrorCodeService {

    @Autowired
    private ErrorCodeRepository repository;

    public ErrorCode create(ErrorCode errorCode, String username) {
        errorCode.setStatus(Status.PENDING);
        errorCode.setCreatedBy(username);
        errorCode.setCreatedAt(LocalDateTime.now());
        return repository.save(errorCode);
    }

    public ErrorCode approve(Long id, String admin) {
        ErrorCode ec = repository.findById(id)
                .orElseThrow();
        ec.setStatus(Status.APPROVED);
        ec.setApprovedBy(admin);
        return repository.save(ec);
    }

    public List<ErrorCode> findApproved() {
        return repository.findByStatus(Status.APPROVED);
    }

    public List<ErrorCode> findPending() {
        return repository.findByStatus(Status.PENDING);
    }
}
