package com.dentaflow.doctorservice.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class StartupLogger {

    @Value("${server.port:8084}")
    private String serverPort;

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        log.info("\n" +
                        "========================================\n" +
                        "   👨‍⚕️ DOCTOR SERVICE STARTED!\n" +
                        "========================================\n" +
                        "   Port:         http://localhost:{}\n" +
                        "   Health:       http://localhost:{}/api/doctors/health\n" +
                        "   Swagger UI:   http://localhost:{}/swagger-ui/index.html\n" +
                        "   API Docs:     http://localhost:{}/v3/api-docs\n" +
                        "   Eureka:       http://localhost:8761\n" +
                        "========================================\n",
                serverPort, serverPort, serverPort, serverPort);
    }
}
