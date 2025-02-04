package com.example.kispstock.application.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class StockSearchView {

  private String stockCode;
  private String stockName;
  private String market;

}
