package com.fq.fqsensors.temperature.monitoring.domain.service;

import com.fq.fqsensors.temperature.monitoring.api.model.TemperatureLogOutput;
import com.fq.fqsensors.temperature.monitoring.domain.model.SensorId;
import com.fq.fqsensors.temperature.monitoring.domain.model.SensorMonitoring;
import com.fq.fqsensors.temperature.monitoring.domain.model.TemperatureLog;
import com.fq.fqsensors.temperature.monitoring.domain.model.TemperatureLogId;
import com.fq.fqsensors.temperature.monitoring.domain.repository.SensorMonitoringRepository;
import com.fq.fqsensors.temperature.monitoring.domain.repository.TemperatureLogRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.time.ZoneId;

@Service
@RequiredArgsConstructor
@Slf4j
public class TemperatureMonitoringService {

    private final SensorMonitoringRepository sensorMonitoringRepository;
    private final TemperatureLogRepository temperatureLogRepository;

    @Transactional
    public void processTemperatureReading(TemperatureLogOutput temperatureLogOutput){

        sensorMonitoringRepository.findById(new SensorId(temperatureLogOutput.sensorId()))
                .ifPresentOrElse(sensor -> handleSensorMonitoring(temperatureLogOutput, sensor),
                        () -> logIgnoredTemperature(temperatureLogOutput));


    }

    private void handleSensorMonitoring(TemperatureLogOutput temperatureLogOutput, SensorMonitoring sensor) {
        if (sensor.isEnebled()) {
            sensor.setUpdatedAt(OffsetDateTime.now(ZoneId.systemDefault()));
            sensor.setLastTemperature(temperatureLogOutput.value());
            sensorMonitoringRepository.save(sensor);

            TemperatureLog temperatureLog = TemperatureLog.builder()
                    .id(new TemperatureLogId(temperatureLogOutput.id()))
                    .registeredAt(temperatureLogOutput.registeredAt())
                    .value(temperatureLogOutput.value())
                    .sensorId(new SensorId(temperatureLogOutput.sensorId()))
                    .build();

            temperatureLogRepository.save(temperatureLog);

            log.info("Temperature Updated: SensorId: {} Temperature: {}", temperatureLogOutput.sensorId(), temperatureLogOutput.value());

        }else {
            logIgnoredTemperature(temperatureLogOutput);
        }

    }

    private void logIgnoredTemperature(TemperatureLogOutput temperatureLogOutput) {
        log.info("Temperature Ignored: SensorId: {} Temperature: {}", temperatureLogOutput.sensorId(), temperatureLogOutput.value());

    }


}
