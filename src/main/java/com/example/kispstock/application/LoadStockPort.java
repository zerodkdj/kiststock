package com.example.kispstock.application;

import com.example.kispstock.application.view.ChangeRateView;
import com.example.kispstock.application.view.PriceView;
import com.example.kispstock.application.view.StockInfoView;
import com.example.kispstock.application.view.VolumeView;
import java.util.List;

public interface LoadStockPort {

  PriceView getPrice(String stockCode);

  List<VolumeView> getVolums();

  List<ChangeRateView> getChageRates(String sortType);

  StockInfoView getStockInfo(String stockCode);
}
