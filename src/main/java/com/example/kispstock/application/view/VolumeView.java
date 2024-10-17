package com.example.kispstock.application.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class VolumeView {

  private String name;
  private String price;
  private String changeAmount;
  private String rateofChange;
  private String volume;
  private String stockCode;

}
