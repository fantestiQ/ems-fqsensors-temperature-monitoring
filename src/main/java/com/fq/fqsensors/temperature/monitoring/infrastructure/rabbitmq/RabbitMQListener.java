package com.fq.fqsensors.temperature.monitoring.infrastructure.rabbitmq;

import com.fq.fqsensors.temperature.monitoring.api.model.TemperatureLogOutput;
import com.fq.fqsensors.temperature.monitoring.domain.service.TemperatureMonitoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;


import static com.fq.fqsensors.temperature.monitoring.infrastructure.rabbitmq.RabbitMQConfig.QUEUE_NAME;


@Component
@RequiredArgsConstructor
public class RabbitMQListener {

    private final TemperatureMonitoringService service;

    @RabbitListener(queues = QUEUE_NAME, concurrency = "2-3")
    public void handle(@Payload TemperatureLogOutput payload){
        service.processTemperatureReading(payload);
    }

}
