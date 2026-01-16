package com.jagjeet.lookup.autoconfigure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.ReactiveDefaultLookupAPI;
import com.jagjeet.lookup.core.api.ReactiveLookupAPI;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import com.jagjeet.lookup.core.service.ReactiveLookupService;
import com.jagjeet.lookup.properties.LookupMode;
import com.jagjeet.lookup.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnProperty(prefix = "lookup", name = "lookupMode", havingValue = LookupMode.REACTIVE_MODE)
public class ReactiveLookupAutoConfigure {

    @Bean
    public ReactiveLookupAPI lookupAPI(ReactiveLookupRepository reactiveLookupRepository, ObjectMapper objectMapper) {
        ReactiveLookupService lookupService = new ReactiveLookupService(reactiveLookupRepository, objectMapper);
        return new ReactiveDefaultLookupAPI(lookupService);
    }

}
