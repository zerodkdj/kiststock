package com.example.kispstock.infra.jpa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "stock")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Stock {

  @Id
  @Column(name = "stock_code", length = 20)
  private String stockCode;

  @Column(name = "stock_name", length = 100, nullable = false)
  private String stockName;

  @Column(name = "market", length = 20, nullable = false)
  private String market;

  public Stock(String stockCode, String stockName, String market) {
    this.stockCode = stockCode;
    this.stockName = stockName;
    this.market = market;
  }
}