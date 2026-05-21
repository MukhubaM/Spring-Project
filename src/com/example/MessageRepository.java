package com.example;

import org.springframework.stereotype.Repository;

@Repository
public class MessageRepository {
    public void saveMessage(String message) {
        System.out.println("Message saved: " + message);
    }
}