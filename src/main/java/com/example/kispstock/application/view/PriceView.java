package com.example.kispstock.application.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class PriceView {

  private String price;
  private String changeAmount;
  private String changeRate;
  private String stockCode;

}
