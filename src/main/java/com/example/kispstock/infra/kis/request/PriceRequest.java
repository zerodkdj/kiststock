package com.example.kispstock.infra.kis.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import lombok.Getter;

@Getter
public class PriceRequest {

  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
      .setSerializationInclusion(JsonInclude.Include.NON_NULL);
  private static final String VOLUME_PRICE_TR_ID = "FHKST01010100";

  @JsonProperty("FID_COND_MRKT_DIV_CODE")
  private String fidCondMrktDivCode = "J";

  public static PriceRequest defaultRequest() {
    return new PriceRequest();
  }

  public Map<String, String> toQueryMap() {
    return OBJECT_MAPPER.convertValue(
        this,
        new TypeReference<Map<String, String>>() {
        }
    );
  }

  public String getTrId() {
    return VOLUME_PRICE_TR_ID;
  }
}
