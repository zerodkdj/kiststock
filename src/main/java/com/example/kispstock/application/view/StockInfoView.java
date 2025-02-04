package com.example.kispstock.application.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class StockInfoView {

  private String stockCode;
  private String stockName;
  private String stockNameAbbr;
  private String marketId;
  private String listedShares;
  private String industryCode;
  private String industryName;
  private String kospi200Item;
  private String todayClosePrice;
  private String yesterdayClosePrice;
  private String adminItem;
  private String tradingStop;

}
