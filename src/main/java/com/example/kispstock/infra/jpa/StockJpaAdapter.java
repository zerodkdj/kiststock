package com.example.kispstock.infra.jpa;

import com.example.kispstock.application.SearchStockPort;
import com.example.kispstock.application.view.StockSearchView;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
@RequiredArgsConstructor
public class StockJpaAdapter implements SearchStockPort {

  private final StockRepository stockRepository;

  @Override
  public List<StockSearchView> searchByName(String stockName) {
    List<Stock> stocks = !StringUtils.hasText(stockName)
        ? stockRepository.findAll()
        : stockRepository.findByStockNameContaining(stockName);

    return stocks.stream()
        .map(stock -> StockSearchView.builder()
            .stockCode(stock.getStockCode())
            .stockName(stock.getStockName())
            .market(stock.getMarket())
            .build())
        .toList();
  }
}
