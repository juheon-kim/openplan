package com.openplan.app.config;


import com.openplan.common.config.security.YamlPropertySourceFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource(ignoreResourceNotFound = true, value = {
        "classpath:application-${spring.profiles.active}.yml" ,
        "classpath:application-common-${spring.profiles.active}.yml"
}, factory = YamlPropertySourceFactory.class)
public class PropertiesConfig {
}