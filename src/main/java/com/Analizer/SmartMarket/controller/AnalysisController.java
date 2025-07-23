package com.Analizer.SmartMarket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Analizer.SmartMarket.service.ChatService;
import com.Analizer.SmartMarket.service.ServiceLayer;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class AnalysisController {

    private final ServiceLayer service;
    private final ChatService chatService;
    
    public AnalysisController(ServiceLayer service, ChatService chatService) {
        this.service = service;
        this.chatService = chatService;
    }

    @GetMapping("/analyze/query")
    public ResponseEntity<?> executeAnalysisQuery(
            @RequestParam String message,
            @RequestParam(required = false) String resultType) {
        
        try {
            Class<?> targetClass = resultType != null ? 
                Class.forName(resultType) : 
                Object.class;

            Optional<?> result = service.executeQuery(message, targetClass);
            
            return result.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.noContent().build());
                       
        } catch (ClassNotFoundException e) {
            return ResponseEntity.badRequest()
                               .body("Geçersiz resultType: " + resultType);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                               .body("Sorgu hatası: " + e.getMessage());
        }
    }
    
    @GetMapping("/chat")
    public String chattingMethod(@RequestParam String message) { 
    	return chatService.chattingMethod(message);
    }
}