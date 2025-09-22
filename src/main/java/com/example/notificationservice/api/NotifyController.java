package com.example.notificationservice.api;

import com.example.notificationservice.api.dto.NotifyRequest;
import com.example.notificationservice.service.MailService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notify")
public class NotifyController {

    private static final Logger log = LoggerFactory.getLogger(NotifyController.class);

    private final MailService mailService;

    public NotifyController(MailService mailService) {
        this.mailService = mailService;
    }

    @PostMapping
    public ResponseEntity<Void> send(@RequestBody @Valid NotifyRequest req) {
        String subject;
        String body;

        switch (req.getOperation()) {
            case "CREATE" -> {
                subject = "Уведомление о создании аккаунта";
                body = "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.";
            }
            case "DELETE" -> {
                subject = "Уведомление об удалении аккаунта";
                body = "Здравствуйте! Ваш аккаунт был удалён.";
            }
            default -> {
                log.warn("Получена неизвестная операция: {}", req.getOperation());
                return ResponseEntity.badRequest().build();
            }
        }

        mailService.sendEmail(req.getEmail(), subject, body);
        log.info("📤 Письмо отправлено на {} через REST API", req.getEmail());
        return ResponseEntity.accepted().build();
    }
}