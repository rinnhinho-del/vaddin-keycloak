package org.vaadin.example.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.vaadin.example.enums.Status;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "error_code")
public class ErrorCode {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;           // Mã lỗi

    private String description;    // Mô tả

    private String createdBy;       // Người tạo

    private String approvedBy;      // Người phê duyệt

    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private Status status;
}

