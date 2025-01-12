package com.example.kispstock.application;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

  private final StockDataLoader stockDataLoader;

  @Override
  public void run(String... args) {
    log.info("Starting stock data initialization...");
    stockDataLoader.loadKospiStocks();
    log.info("Stock data initialization completed");
  }
}