package com.uob.notification.template_service.dto;

import lombok.Data;

@Data
public class TemplateRequest {
    private String title;
    private String mode;     // SMS / EMAIL / PUSH
    private String content;  // HTML or plain text
}
