package com.workmotion.service.core.configuration;

import org.modelmapper.ModelMapper;
import org.modelmapper.module.jdk8.Jdk8Module;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ServiceConfiguration {
  @Bean
  @Primary
  public ModelMapper modelMapper() {
    return new ModelMapper().registerModule(new Jdk8Module());
  }
}
