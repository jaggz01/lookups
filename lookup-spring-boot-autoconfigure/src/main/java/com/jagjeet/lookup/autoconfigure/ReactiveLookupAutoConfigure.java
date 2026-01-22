package com.jagjeet.lookup.autoconfigure;

import com.jagjeet.lookup.core.api.ReactiveDefaultLookupAPI;
import com.jagjeet.lookup.core.api.ReactiveLookupAPI;
import com.jagjeet.lookup.core.repository.ReactiveLookupRepository;
import com.jagjeet.lookup.core.service.ReactiveLookupService;
import com.jagjeet.lookup.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import tools.jackson.databind.ObjectMapper;

@AutoConfiguration(afterName = {
        "org.springframework.boot.data.couchbase.autoconfigure.DataCouchbaseReactiveAutoConfiguration",
        "org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration"
})
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.REACTIVE)
public class ReactiveLookupAutoConfigure {

    @Bean
    public ReactiveLookupAPI lookupAPI(ReactiveLookupRepository reactiveLookupRepository, ObjectMapper objectMapper) {
        ReactiveLookupService lookupService = new ReactiveLookupService(reactiveLookupRepository, objectMapper);
        return new ReactiveDefaultLookupAPI(lookupService);
    }

}
