package com.example.kispstock.infra.kis.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class StockInfoRequest {

  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
      .setSerializationInclusion(JsonInclude.Include.NON_NULL);
  private static final String STOCK_INFO_TR_ID = "CTPF1002R";

  @JsonProperty("PRDT_TYPE_CD")
  private String prdtTypeCd;

  @JsonProperty("PDNO")
  private String pdno;

  public static StockInfoRequest of(String stockCode) {
    return StockInfoRequest.builder()
        .prdtTypeCd("300")
        .pdno(stockCode)
        .build();
  }

  public Map<String, String> toQueryMap() {
    return OBJECT_MAPPER.convertValue(
        this,
        new TypeReference<Map<String, String>>() {
        }
    );
  }

  public String getTrId() {
    return STOCK_INFO_TR_ID;
  }
}