package com.example.notificationservice.events;

import com.example.notificationservice.service.MailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserEventListener {

    private static final Logger log = LoggerFactory.getLogger(UserEventListener.class);

    private final MailService mailService;

    public UserEventListener(MailService mailService) {
        this.mailService = mailService;
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "notification-service")
    public void handle(UserEvent event) {
        try {
            log.info("📩 Получено событие из Kafka: operation={}, email={}, age={}",
                    event.getOperation(), event.getEmail(), event.getAge());

            String subject;
            String body;

            switch (event.getOperation()) {
                case "CREATE" -> {
                    subject = "Уведомление о создании аккаунта";
                    body = "Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.";
                }
                case "DELETE" -> {
                    subject = "Уведомление об удалении аккаунта";
                    body = "Здравствуйте! Ваш аккаунт был удалён.";
                }
                default -> {
                    subject = "Неизвестная операция";
                    body = "Получено неизвестное событие.";
                }
            }

            mailService.sendEmail(event.getEmail(), subject, body);
            log.info("📤 Письмо отправлено на {}", event.getEmail());

        } catch (Exception e) {
            log.error("❌ Ошибка при обработке события из Kafka", e);
        }
    }
}