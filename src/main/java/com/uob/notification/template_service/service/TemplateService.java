package com.uob.notification.template_service.service;

import java.util.List;
import  com.uob.notification.template_service.dto.TemplateRequest;
import  com.uob.notification.template_service.entity.TemplateEntity;
public interface TemplateService {

    TemplateEntity createTemplate(TemplateRequest request);

    List<TemplateEntity> getAllTemplates();

    TemplateEntity getTemplateById(Long id);

    TemplateEntity updateTemplate(Long id, TemplateRequest request);

    void deleteTemplate(Long id);

    List<TemplateEntity> searchTemplates(String title, String mode);

}
