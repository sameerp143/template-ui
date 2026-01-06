package com.uob.notification.template_service;

import com.uob.notification.template_service.controller.TemplateController;
import com.uob.notification.template_service.entity.TemplateEntity;
import com.uob.notification.template_service.service.TemplateService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TemplateController.class)
class TemplateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TemplateService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllTemplates_shouldReturnOk() throws Exception {
        when(service.getAllTemplates()).thenReturn(List.of(new TemplateEntity()));

        mockMvc.perform(get("/api/templates"))
                .andExpect(status().isOk());
    }

    @Test
    void createTemplate_shouldReturnCreated() throws Exception {
        TemplateEntity entity = new TemplateEntity();
        entity.setTitle("Test");

        when(service.createTemplate(any())).thenReturn(entity);

        mockMvc.perform(post("/api/templates")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                            {
                              "title": "Test",
                              "mode": "EMAIL",
                              "content": "<p>Hello</p>"
                            }
                        """))
                .andExpect(status().isOk());
    }

    @Test
    void deleteTemplate_shouldReturnOk() throws Exception {
        doNothing().when(service).deleteTemplate(1L);

        mockMvc.perform(delete("/api/templates/1"))
                .andExpect(status().isOk());
    }

    @Test
    void getTemplateById_api() throws Exception {
        when(service.getTemplateById(1L))
                .thenReturn(new TemplateEntity());

        mockMvc.perform(get("/api/templates/1"))
                .andExpect(status().isOk());
    }

    @Test
    void updateTemplate_api() throws Exception {
        when(service.updateTemplate(eq(1L), any()))
                .thenReturn(new TemplateEntity());

        mockMvc.perform(put("/api/templates/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                {
                  "title": "Fraud Alert",
                  "mode": "EMAIL",
                  "content": "<p>Test</p>"
                }
            """))
                .andExpect(status().isOk());
    }

    @Test
    void searchTemplate_api() throws Exception {
        when(service.searchTemplates("A","SMS"))
                .thenReturn(List.of(new TemplateEntity()));

        mockMvc.perform(get("/api/templates/search")
                        .param("A", "SMS"))
                .andExpect(status().isOk());
    }

}

