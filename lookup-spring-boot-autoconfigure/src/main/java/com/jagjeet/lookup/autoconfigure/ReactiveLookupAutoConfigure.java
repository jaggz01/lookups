package com.jagjeet.lookup.autoconfigure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.LookupAPI;
import com.jagjeet.lookup.core.api.ReactiveDefaultLookupAPI;
import com.jagjeet.lookup.core.api.ReactiveLookupAPI;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import com.jagjeet.lookup.core.service.ReactiveLookupService;
import com.jagjeet.lookup.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Mono;

@AutoConfiguration
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnBean(LookupAPI.class)
@ConditionalOnClass(Mono.class)
public class ReactiveLookupAutoConfigure {

    @Bean
    public ReactiveLookupService lookupService(ReactiveLookupRepository reactiveLookupRepository, ObjectMapper objectMapper) {
        return new ReactiveLookupService(reactiveLookupRepository, objectMapper);
    }

    @Bean
    public ReactiveLookupAPI lookupAPI(ReactiveLookupService lookupService) {
        return new ReactiveDefaultLookupAPI(lookupService);
    }

}
