package com.example.notificationservice.kafka;

import com.example.notificationservice.events.UserEvent;
import com.example.notificationservice.testutil.GreenMailSupport;
import com.icegreen.greenmail.util.GreenMailUtil;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.test.context.EmbeddedKafka;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}",
        "spring.kafka.consumer.properties.spring.json.use.type.headers=false",
        "app.kafka.topic=user-events"
})
@EmbeddedKafka(partitions = 1, topics = {"user-events"})
class KafkaToMailIT extends GreenMailSupport {

    @Autowired
    KafkaTemplate<String, Object> kafkaTemplate;

    @Test
    void sendsMailOnCreateEvent() throws Exception {
        kafkaTemplate.send("user-events", new UserEvent("CREATE", "kafka@example.com", 30)).get();

        Thread.sleep(800); // ждём доставку письма

        MimeMessage[] msgs = greenMail.getReceivedMessages();
        assertThat(msgs).hasSize(1);
        assertThat(msgs[0].getSubject()).isEqualTo("Уведомление о создании аккаунта");
        String body = GreenMailUtil.getBody(msgs[0]);
        assertThat(body).contains("Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
    }
}