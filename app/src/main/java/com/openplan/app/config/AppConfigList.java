package com.openplan.app.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


@Configuration
@Import({
        PropertiesConfig.class,
        DataLoader.class,
        GlobalExceptionHandler.class
})
public class AppConfigList {
}