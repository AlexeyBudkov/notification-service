package com.example.notificationservice.testutil;

import com.icegreen.greenmail.util.GreenMail;
import com.icegreen.greenmail.util.ServerSetupTest;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public abstract class GreenMailSupport {

    protected static GreenMail greenMail;

    @BeforeAll
    static void startMail() {
        greenMail = new GreenMail(ServerSetupTest.SMTP);
        greenMail.start();
    }

    @AfterAll
    static void stopMail() {
        if (greenMail != null) {
            greenMail.stop();
        }
    }
}