package com.jagjeet.lookup.autoconfigure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jagjeet.lookup.core.api.DefaultLookupAPI;
import com.jagjeet.lookup.core.api.LookupAPI;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import com.jagjeet.lookup.properties.LookupProperties;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnMissingClass("reactor.core.publisher.Mono")
@RequiredArgsConstructor
public class BlockingLookupAutoConfigure {

    @Bean
    public LookupAPI lookupAPI(LookupRepository lookupRepository, ObjectMapper objectMapper) {
        LookupService lookupService = new LookupService(lookupRepository, objectMapper);
        return new DefaultLookupAPI(lookupService);
    }
}
