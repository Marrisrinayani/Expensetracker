package com.example.springcontext;


import org.springframework.stereotype.Service;

@Service
public interface NotificationService {
    void notification(String msg);
}
