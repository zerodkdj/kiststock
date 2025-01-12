package com.example.kispstock.application;

import com.example.kispstock.application.view.StockSearchView;
import java.util.List;

public interface SearchStockPort {

  List<StockSearchView> searchByName(String stockName);

}
