package com.uob.notification.template_service.repository;


import com.uob.notification.template_service.entity.TemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TemplateRepository extends JpaRepository<TemplateEntity, Long> {

    List<TemplateEntity> findByTitleContainingIgnoreCase(String title);

    List<TemplateEntity> findByMode(String mode);

    List<TemplateEntity> findByTitleContainingIgnoreCaseAndMode(String title, String mode);


}
