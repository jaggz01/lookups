package com.jagjeet.lookup.properties;

import com.github.benmanes.caffeine.cache.CaffeineSpec;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(value = "lookup")
@Data
public class LookupProperties {
    private boolean enabled = true;
    private boolean cacheEnabled = true;
    private Duration cacheTTL;
    private CaffeineSpec caffeineSpec;
}
