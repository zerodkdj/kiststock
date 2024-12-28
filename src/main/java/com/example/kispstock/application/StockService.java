package com.example.kispstock.application;

import com.example.kispstock.application.view.ChangeRateView;
import com.example.kispstock.application.view.PriceView;
import com.example.kispstock.application.view.StockInfoView;
import com.example.kispstock.application.view.StockSearchView;
import com.example.kispstock.application.view.VolumeView;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StockService implements GetStockUseCase {

  private final LoadStockPort loadStockPort;
  private final SearchStockPort searchStockPort;

  @Override
  public PriceView getPrice(String stockCode) {
    return loadStockPort.getPrice(stockCode);
  }

  @Override
  public List<VolumeView> getVolums() {
    return loadStockPort.getVolums();
  }

  @Override
  public List<ChangeRateView> getChangeRates(String sortType) {
    return loadStockPort.getChageRates(sortType);
  }

  @Override
  public StockInfoView getStockInfo(String stockCode) {
    return loadStockPort.getStockInfo(stockCode);
  }

  @Override
  public List<StockSearchView> searchByName(String stockName) {
    return searchStockPort.searchByName(stockName);
  }
}
