package com.uob.notification.template_service;

import com.uob.notification.template_service.dto.TemplateRequest;
import com.uob.notification.template_service.entity.TemplateEntity;
import com.uob.notification.template_service.repository.TemplateRepository;
import com.uob.notification.template_service.service.TemplateServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TemplateServiceImplTest {

    @Mock
    private TemplateRepository repository;

    @InjectMocks
    private TemplateServiceImpl service;

    @Test
    void createTemplate_shouldSaveAndReturnEntity() {
        TemplateRequest request = new TemplateRequest();
        request.setTitle("Test");
        request.setMode("EMAIL");
        request.setContent("<p>Hello</p>");

        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        TemplateEntity result = service.createTemplate(request);

        assertEquals("Test", result.getTitle());
        assertEquals("EMAIL", result.getMode());
        verify(repository, times(1)).save(any());
    }

    @Test
    void getAllTemplates_shouldReturnList() {
        when(repository.findAll()).thenReturn(List.of(new TemplateEntity()));

        List<TemplateEntity> result = service.getAllTemplates();

        assertEquals(1, result.size());
    }

    @Test
    void getTemplateById_shouldReturnEntity() {
        TemplateEntity entity = new TemplateEntity();
        entity.setId(1L);

        when(repository.findById(1L)).thenReturn(Optional.of(entity));

        TemplateEntity result = service.getTemplateById(1L);

        assertEquals(1L, result.getId());
    }

    @Test
    void getTemplateById_shouldThrowException_whenNotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.getTemplateById(1L));
    }

    @Test
    void updateTemplate_shouldUpdateFields() {
        TemplateEntity entity = new TemplateEntity();
        entity.setId(1L);

        TemplateRequest request = new TemplateRequest();
        request.setTitle("Updated");
        request.setMode("SMS");
        request.setContent("Text");

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(repository.save(any())).thenReturn(entity);

        TemplateEntity result = service.updateTemplate(1L, request);

        assertEquals("Updated", result.getTitle());
        assertEquals("SMS", result.getMode());
    }

    @Test
    void deleteTemplate_shouldCallRepository() {
        service.deleteTemplate(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void findById_success() {
        TemplateEntity entity = new TemplateEntity();
        entity.setId(1L);

        when(repository.findById(1L))
                .thenReturn(Optional.of(entity));

        TemplateEntity result = service.getTemplateById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
    }

    @Test
    void findById_notFound_shouldThrowException() {
        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.getTemplateById(1L));
    }

    @Test
    void updateTemplate_success() {
        TemplateEntity existing = new TemplateEntity();
        existing.setId(1L);
        existing.setTitle("Old");

        TemplateRequest request = new TemplateRequest();
        request.setTitle("New");
        request.setMode("EMAIL");
        request.setContent("<p>Updated</p>");

        when(repository.findById(1L))
                .thenReturn(Optional.of(existing));
        when(repository.save(any()))
                .thenReturn(existing);

        TemplateEntity updated =
                service.updateTemplate(1L, request);

        assertEquals("New", updated.getTitle());
        assertEquals("EMAIL", updated.getMode());
    }

    @Test
    void updateTemplate_notFound_shouldThrowException() {
        when(repository.findById(1L))
                .thenReturn(Optional.empty());

        TemplateRequest request = new TemplateRequest();

        assertThrows(RuntimeException.class,
                () -> service.updateTemplate(1L, request));
    }

    @Test
    void searchTemplatesByTitle_success() {
        TemplateEntity entity= new TemplateEntity();
        entity.setTitle("A");
        entity.setMode("MAIL");
        entity.setId(1L);
        entity.setCreatedAt(Instant.now());

        when(repository.findByTitleContainingIgnoreCase("A"))
                .thenReturn(List.of(entity));

        List<TemplateEntity> result =
                service.searchTemplates("A", null);

        assertEquals(1, result.size());
    }

    @Test
    void searchTemplatesFindAll_success() {
        TemplateEntity entity= new TemplateEntity();
        entity.setTitle("A");
        entity.setMode("MAIL");
        entity.setId(1L);
        entity.setCreatedAt(Instant.now());
        TemplateEntity entity2= new TemplateEntity();
        entity.setTitle("B");
        entity.setMode("SMS");
        entity.setId(3L);
        entity.setCreatedAt(Instant.now());

        when(repository.findAll())
                .thenReturn(List.of(entity,
                        entity2));

        List<TemplateEntity> result =
                service.searchTemplates(null, null);

        assertEquals(2, result.size());
    }

    @Test
    void searchTemplatesFindByMode_success() {
        TemplateEntity entity= new TemplateEntity();
        entity.setTitle("A");
        entity.setMode("MAIL");
        entity.setId(1L);
        entity.setCreatedAt(Instant.now());

        when(repository.findByMode("MAIL"))
                .thenReturn(List.of(entity));

        List<TemplateEntity> result =
                service.searchTemplates(null, "MAIL");

        assertEquals("MAIL", result.getFirst().getMode());
    }

    @Test
    void searchTemplatesFindByTileAndMode_success() {
        TemplateEntity entity= new TemplateEntity();
        entity.setTitle("A");
        entity.setMode("MAIL");
        entity.setId(1L);
        entity.setCreatedAt(Instant.now());

        when(repository.findByTitleContainingIgnoreCaseAndMode("A", "MAIL"))
                .thenReturn(List.of(entity));

        List<TemplateEntity> result =
                service.searchTemplates("A", "MAIL");

        assertEquals(1, result.size());
    }

}
