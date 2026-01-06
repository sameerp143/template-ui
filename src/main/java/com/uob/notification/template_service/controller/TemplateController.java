package com.uob.notification.template_service.controller;
import com.uob.notification.template_service.dto.TemplateRequest;
import com.uob.notification.template_service.entity.TemplateEntity;
import com.uob.notification.template_service.service.TemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/templates")
@RequiredArgsConstructor
@CrossOrigin
public class TemplateController {

    private final TemplateService templateService; //lombok will generate the constructor

//    public TemplateController(TemplateService templateService) {
//        this.templateService = templateService;
//    }

    @PostMapping
    public TemplateEntity create(@RequestBody TemplateRequest request) {
        return templateService.createTemplate(request);
    }

    @GetMapping
    public List<TemplateEntity> getAll() {
        return templateService.getAllTemplates();
    }

    @GetMapping("/{id}")
    public TemplateEntity getById(@PathVariable Long id) {
        return templateService.getTemplateById(id);
    }

    @PutMapping("/{id}")
    public TemplateEntity update(
            @PathVariable Long id,
            @RequestBody TemplateRequest request) {
        return templateService.updateTemplate(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        templateService.deleteTemplate(id);
    }

    @GetMapping("/search")
    public List<TemplateEntity> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String mode) {

        return templateService.searchTemplates(title, mode);
    }




}
