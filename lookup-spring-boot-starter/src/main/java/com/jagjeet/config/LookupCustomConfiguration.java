package com.jagjeet.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.couchbase.core.convert.CouchbaseCustomConversions;
import org.springframework.data.couchbase.core.convert.MappingCouchbaseConverter;
import org.springframework.data.couchbase.core.mapping.CouchbaseMappingContext;

@Configuration
public class LookupCustomConfiguration {

    @Bean
    @ConditionalOnClass( {MappingCouchbaseConverter.class} )
    public MappingCouchbaseConverter getMappingCouchbaseConverter(CouchbaseMappingContext couchbaseMappingContext,
                                             CouchbaseCustomConversions couchbaseCustomConversions) {
        return new MappingCouchbaseConverter(couchbaseMappingContext, null, couchbaseCustomConversions);
    }
}
