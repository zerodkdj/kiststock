package com.example.kispstock.infra.kis.config;

import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KisFeignConfig {

  @Bean
  public RequestInterceptor kisFeignClientInterceptor() {
    return new KisFeignClientInterceptor();
  }
}
