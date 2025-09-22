package com.example.notificationservice.controller;

import com.example.notificationservice.service.MailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mail")
public class MailController {

    private final MailService mailService;

    public MailController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping("/send")
    public ResponseEntity<String> sendMail(@RequestParam String email,
                                           @RequestParam String message) {
        mailService.sendEmail(email, "Уведомление", message);
        return ResponseEntity.accepted()
                .body("Письмо отправлено на " + email);
    }
}
