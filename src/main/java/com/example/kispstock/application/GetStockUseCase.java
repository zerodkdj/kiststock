package com.example.kispstock.application;

import com.example.kispstock.application.view.ChangeRateView;
import com.example.kispstock.application.view.PriceView;
import com.example.kispstock.application.view.StockInfoView;
import com.example.kispstock.application.view.StockSearchView;
import com.example.kispstock.application.view.VolumeView;
import java.util.List;

public interface GetStockUseCase {

  PriceView getPrice(String stockCode);

  List<VolumeView> getVolums();

  List<ChangeRateView> getChangeRates(String sortType);

  StockInfoView getStockInfo(String stockCode);

  List<StockSearchView> searchByName(String stockName);
}
