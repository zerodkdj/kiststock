package com.example.kispstock.infra.kis.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class StockApiResponseAll<T> {

  @JsonProperty("output")
  private List<T> output;

  @JsonProperty("rt_cd")
  private String rtCd;

  @JsonProperty("msg_cd")
  private String msgCd;

  @JsonProperty("msg1")
  private String msg1;
}
