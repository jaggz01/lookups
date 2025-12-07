package com.jagjeet.lookup.autoconfigure;

import com.jagjeet.lookup.autoconfigure.core.api.LookupAPI;
import com.jagjeet.properties.LookupProperties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@AutoConfiguration
@EnableConfigurationProperties(LookupProperties.class)
@ConditionalOnBean(LookupAPI.class)
public class LookupAutoConfigure {
}
