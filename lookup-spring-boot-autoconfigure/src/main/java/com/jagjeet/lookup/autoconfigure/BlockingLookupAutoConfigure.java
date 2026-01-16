package com.jagjeet.lookup.autoconfigure;

import com.jagjeet.lookup.core.api.DefaultLookupAPI;
import com.jagjeet.lookup.core.api.LookupAPI;
import com.jagjeet.lookup.core.repository.LookupRepository;
import com.jagjeet.lookup.core.service.LookupService;
import com.jagjeet.lookup.properties.LookupMode;
import com.jagjeet.lookup.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.data.couchbase.repository.config.EnableCouchbaseRepositories;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

@AutoConfiguration(afterName = {
        "org.springframework.boot.data.couchbase.autoconfigure.DataCouchbaseAutoConfiguration",
        "org.springframework.boot.jackson.autoconfigure.JacksonAutoConfiguration"
})
@EnableConfigurationProperties(LookupProperties.class)
@EnableCouchbaseRepositories(basePackages = "com.jagjeet.lookup.core.repository")
@ConditionalOnProperty( prefix = "lookup", name = "lookupMode", havingValue = LookupMode.BLOCKING_MODE)
public class BlockingLookupAutoConfigure {
    @Bean
    @ConditionalOnBean(JsonMapper.class)
    public ObjectMapper objectMapperBridge(JsonMapper jsonMapper) {
        return jsonMapper;  // expose Jackson’s JsonMapper also as ObjectMapper
    }

    @Bean
    public LookupAPI lookupAPI(LookupRepository lookupRepository, JsonMapper jsonMapper) {
        LookupService lookupService = new LookupService(lookupRepository, jsonMapper);
        return new DefaultLookupAPI(lookupService);
    }
}
