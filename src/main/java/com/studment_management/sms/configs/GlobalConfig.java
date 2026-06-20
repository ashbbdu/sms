package com.studment_management.sms.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class GlobalConfig {


    @Bean
    ModelMapper getModelMapper () {
        return new ModelMapper();
    }

}
