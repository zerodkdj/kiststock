package com.example.kispstock.infra.kis.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import lombok.Getter;

@Getter
public class VolumeRequest {

  private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
      .setSerializationInclusion(JsonInclude.Include.NON_NULL);
  private static final String VOLUME_RANK_TR_ID = "FHPST01710000";

  @JsonProperty("FID_COND_MRKT_DIV_CODE")
  private String fidCondMrktDivCode = "J";

  @JsonProperty("FID_COND_SCR_DIV_CODE")
  private String fidCondScrDivCode = "20171";

  @JsonProperty("FID_INPUT_ISCD")
  private String fidInputIscd = "0000";

  @JsonProperty("FID_DIV_CLS_CODE")
  private String fidDivClsCode = "0";

  @JsonProperty("FID_BLNG_CLS_CODE")
  private String fidBlngClsCode = "0";

  @JsonProperty("FID_TRGT_CLS_CODE")
  private String fidTrgtClsCode = "111111111";

  @JsonProperty("FID_TRGT_EXLS_CLS_CODE")
  private String fidTrgtExlsClsCode = "0000000000";

  @JsonProperty("FID_INPUT_PRICE_1")
  private String fidInputPrice1 = "0";

  @JsonProperty("FID_INPUT_PRICE_2")
  private String fidInputPrice2 = "0";

  @JsonProperty("FID_VOL_CNT")
  private String fidVolCnt = "";

  @JsonProperty("FID_INPUT_DATE_1")
  private String fidInputDate1 = "";

  public static VolumeRequest defaultRequest() {
    return new VolumeRequest();
  }

  public Map<String, String> toQueryMap() {
    return OBJECT_MAPPER.convertValue(
        this,
        new TypeReference<Map<String, String>>() {
        }
    );
  }

  public String getTrId() {
    return VOLUME_RANK_TR_ID;
  }
}
