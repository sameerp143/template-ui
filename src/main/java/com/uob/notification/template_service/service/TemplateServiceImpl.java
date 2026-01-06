package com.uob.notification.template_service.service;

import com.uob.notification.template_service.dto.TemplateRequest;
import com.uob.notification.template_service.entity.TemplateEntity;
import com.uob.notification.template_service.repository.TemplateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TemplateServiceImpl implements TemplateService {

    private final TemplateRepository repository;

//    public TemplateServiceImpl(TemplateRepository repository) {
//        this.repository = repository;
//    }

    @Override
    public TemplateEntity createTemplate(TemplateRequest request) {
        TemplateEntity entity = TemplateEntity.builder()
                .title(request.getTitle())
                .mode(request.getMode())
                .content(request.getContent())
                .createdAt(Instant.now())
                .build();

        return repository.save(entity);
    }

    @Override
    public List<TemplateEntity> getAllTemplates() {
        return repository.findAll();
    }

    @Override
    public TemplateEntity getTemplateById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Template not found"));
    }

    @Override
    public TemplateEntity updateTemplate(Long id, TemplateRequest request) {
        TemplateEntity entity = getTemplateById(id);

        entity.setTitle(request.getTitle());
        entity.setMode(request.getMode());
        entity.setContent(request.getContent());

        return repository.save(entity);
    }

    @Override
    public void deleteTemplate(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<TemplateEntity> searchTemplates(String title, String mode) {

        if (title != null && !title.isBlank() && mode != null && !mode.isBlank()) {
            return repository.findByTitleContainingIgnoreCaseAndMode(title, mode);
        }

        if (title != null && !title.isBlank()) {
            return repository.findByTitleContainingIgnoreCase(title);
        }

        if (mode != null && !mode.isBlank()) {
            return repository.findByMode(mode);
        }

        return repository.findAll();
    }


}
