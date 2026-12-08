package com.fq.fqsensors.temperature.monitoring.domain.service;

import com.fq.fqsensors.temperature.monitoring.api.model.TemperatureLogOutput;
import com.fq.fqsensors.temperature.monitoring.domain.model.SensorId;
import com.fq.fqsensors.temperature.monitoring.domain.repository.SensorAlertRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SensorAlertService {

    private final SensorAlertRepository alertRepository;

    @Transactional
    public void handleAlert(TemperatureLogOutput data){
        alertRepository.findById(new SensorId(data.sensorId()))
                .ifPresentOrElse(alert -> {
                    if (alert.getMaxTemperature() != null &&
                     data.value().compareTo(alert.getMaxTemperature()) >= 0){
                        log.info("Alert Max Temp: SensorId {} Temp {}", data.sensorId(), data.value());
                    } else if (alert.getMinTemperature() != null &&
                            data.value().compareTo(alert.getMinTemperature()) <= 0) {
                                log.info("Alert Min Temp: SensorId {} Temp {}", data.sensorId(), data.value());
                            }
                    else {logIgnoredAlert(data);}
                        }, ()-> logIgnoredAlert(data));
    }

    private static void logIgnoredAlert(TemperatureLogOutput data) {
        log.info("Alert Ignored: SensorId: {} Temperature: {}", data.sensorId(), data.value());
    }
}
