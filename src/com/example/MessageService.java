package com.example;

import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Service
public class MessageService {
    private final MessageRepository repository;
    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }
    @PostConstruct
    public void init() {
        System.out.println("MessageService initialized");
    }
    @PreDestroy
    public void destroy() {
        System.out.println("MessageService destroyed");
    }
    public void sendMessage(String message) {
        repository.saveMessage(message);
    }
}