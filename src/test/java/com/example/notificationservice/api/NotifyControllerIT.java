package com.example.notificationservice.api;

import com.example.notificationservice.api.dto.NotifyRequest;
import com.example.notificationservice.testutil.GreenMailSupport;
import com.icegreen.greenmail.util.GreenMailUtil;
import jakarta.mail.internet.MimeMessage;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class NotifyControllerIT extends GreenMailSupport {

    @Autowired
    TestRestTemplate rest;

    @Test
    void sendsMailOnCreate() throws Exception {
        NotifyRequest req = new NotifyRequest();
        req.setEmail("test@example.com");
        req.setOperation("CREATE");

        ResponseEntity<Void> resp = rest.postForEntity("/api/notify", req, Void.class);
        assertThat(resp.getStatusCode()).isEqualTo(HttpStatus.ACCEPTED);

        MimeMessage[] msgs = greenMail.getReceivedMessages();
        assertThat(msgs).hasSize(1);
        assertThat(msgs[0].getSubject()).isEqualTo("Уведомление о создании аккаунта");
        String content = GreenMailUtil.getBody(msgs[0]);
        assertThat(content).contains("Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
    }
}