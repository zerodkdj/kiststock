package com.example.kispstock.infra.kis.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.beans.factory.annotation.Value;

public class KisFeignClientInterceptor implements RequestInterceptor {

  @Value("${api.kis.appkey}")
  private String appkey;

  @Value("${api.kis.appsecret}")
  private String appsecret;

  @Value("${api.kis.authorization}")
  private String authorization;

  @Value("${api.kis.custtype:P}")
  private String custtype;

  @Override
  public void apply(RequestTemplate template) {
    template.header("appkey", appkey);
    template.header("appsecret", appsecret);
    template.header("authorization", authorization);
    template.header("custtype", custtype);
  }
}
