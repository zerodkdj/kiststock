package com.example.kispstock.application;

import com.example.kispstock.infra.jpa.Stock;
import com.example.kispstock.infra.jpa.StockRepository;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockDataLoader {

  private final StockRepository stockRepository;

  @Transactional
  public void loadKospiStocks() {
    try {
      List<Stock> stocks = parseCsvFile("stock_info.csv");
      stockRepository.saveAll(stocks);
      log.info("Loaded {} stocks", stocks.size());
    } catch (IOException e) {
      log.error("Failed to load stocks", e);
    }
  }

  private List<Stock> parseCsvFile(String fileName) throws IOException {
    List<Stock> stocks = new ArrayList<>();
    ClassPathResource resource = new ClassPathResource(fileName);

    try (BufferedReader reader = new BufferedReader(
        new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8))) {

      // Skip header line
      reader.readLine();

      String line;
      while ((line = reader.readLine()) != null) {
        String[] fields = parseCsvLine(line);

        if (fields.length < 5) {
          continue;
        }

        String stockCode = fields[1].trim(); // short_code
        String stockName = fields[2].trim(); // korean_name
        String market = fields[4].trim();    // market

        if (stockCode.isEmpty() || stockName.isEmpty()) {
          continue;
        }

        stocks.add(new Stock(stockCode, stockName, market));
      }
    }

    return stocks;
  }

  private String[] parseCsvLine(String line) {
    List<String> fields = new ArrayList<>();
    StringBuilder field = new StringBuilder();
    boolean inQuotes = false;

    for (char c : line.toCharArray()) {
      if (c == '"') {
        inQuotes = !inQuotes;
      } else if (c == ',' && !inQuotes) {
        fields.add(field.toString());
        field = new StringBuilder();
      } else {
        field.append(c);
      }
    }
    fields.add(field.toString());

    return fields.toArray(new String[0]);
  }
}