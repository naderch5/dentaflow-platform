package com.dentaflow.gateway.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class StartupLogger {

    @Value("${server.port:8080}")
    private String serverPort;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        log.info("\n" +
                        "========================================\n" +
                        "   🌐 API GATEWAY STARTED!\n" +
                        "========================================\n" +
                        "   Gateway URL: http://localhost:{}\n" +
                        "   Eureka:      http://localhost:8761\n" +
                        "========================================\n" +
                        "   ROUTES:\n" +
                        "   Auth:        http://localhost:{}/api/auth/**\n" +
                        "   Patients:    http://localhost:{}/api/patients/**\n" +
                        "   Doctors:     http://localhost:{}/api/doctors/**\n" +
                        "   Appointments: http://localhost:{}/api/appointments/**\n" +
                        "   Treatments:  http://localhost:{}/api/treatments/**\n" +
                        "   Billing:     http://localhost:{}/api/billing/**\n" +
                        "========================================\n",
                serverPort, serverPort, serverPort, serverPort, serverPort, serverPort, serverPort);
    }
}
