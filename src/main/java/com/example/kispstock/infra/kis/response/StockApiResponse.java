package com.example.kispstock.infra.kis.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StockApiResponse<T> {

  @JsonProperty("output")
  private T output;

  @JsonProperty("rt_cd")
  private String rtCd;

  @JsonProperty("msg_cd")
  private String msgCd;

  @JsonProperty("msg1")
  private String msg1;
}
