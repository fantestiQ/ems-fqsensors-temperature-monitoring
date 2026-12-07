package com.fq.fqsensors.temperature.monitoring.infrastructure.rabbitmq;

import com.fq.fqsensors.temperature.monitoring.api.model.TemperatureLogOutput;
import com.fq.fqsensors.temperature.monitoring.domain.service.TemperatureMonitoringService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.util.Map;

import static com.fq.fqsensors.temperature.monitoring.infrastructure.rabbitmq.RabbitMQConfig.QUEUE_NAME;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitMQListener {

    private final TemperatureMonitoringService service;

    @RabbitListener(queues = QUEUE_NAME)
    public void handle(@Payload TemperatureLogOutput payload){
        service.processTemperatureReading(payload);
    }

}
