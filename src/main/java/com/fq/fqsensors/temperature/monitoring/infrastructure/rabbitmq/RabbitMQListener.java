package com.fq.fqsensors.temperature.monitoring.infrastructure.rabbitmq;

import com.fq.fqsensors.temperature.monitoring.api.model.TemperatureLogOutput;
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

    @RabbitListener(queues = QUEUE_NAME)
    public void handle(@Payload TemperatureLogOutput payload,
                       @Headers Map<String, Object> headers){

        log.info("SensorId: {} Temperature: {}", payload.sensorId(), payload.value());
        log.info("Headers: {}", headers);
    }

}
