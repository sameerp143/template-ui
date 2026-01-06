package com.uob.notification.template_service.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TemplateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(nullable = false)
    private String mode; // SMS, EMAIL, PUSH

    @Lob
    @Column(columnDefinition = "CLOB")
    private String content; // HTML or plain text

    private Instant createdAt;
}
