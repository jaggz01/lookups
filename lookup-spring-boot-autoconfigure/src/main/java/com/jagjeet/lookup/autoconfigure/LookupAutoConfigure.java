package com.jagjeet.lookup.autoconfigure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.LookupAPI;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import com.jagjeet.lookup.core.service.ReactiveLookupService;
import com.jagjeet.lookup.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import reactor.core.publisher.Mono;

@AutoConfiguration
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnBean(LookupAPI.class)
public class LookupAutoConfigure {

    @ConditionalOnClass(Mono.class)
    @Bean
    public ReactiveLookupService lookupService(ReactiveLookupRepository reactiveLookupRepository, ObjectMapper objectMapper) {
        return new ReactiveLookupService(reactiveLookupRepository, objectMapper);
    }

    @ConditionalOnMissingClass("reactor.core.publisher.Mono")
    @Bean
    public LookupService lookupService(LookupRepository lookupRepository, ObjectMapper objectMapper) {
        return new LookupService(lookupRepository, objectMapper);
    }

}
