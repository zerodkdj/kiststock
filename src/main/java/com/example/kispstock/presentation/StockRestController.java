package com.example.kispstock.presentation;

import com.example.kispstock.application.StockService;
import com.example.kispstock.application.view.ChangeRateView;
import com.example.kispstock.application.view.PriceView;
import com.example.kispstock.application.view.StockInfoView;
import com.example.kispstock.application.view.StockSearchView;
import com.example.kispstock.application.view.VolumeView;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "주식 정보", description = "주식 가격, 거래량, 등락률 정보를 제공하는 API")
@RestController
@RequiredArgsConstructor
@RequestMapping("/stocks")
public class StockRestController {

  private final StockService stockService;

  @Operation(summary = "주식 가격 조회", description = "특정 종목 코드의 현재 가격 정보를 조회합니다")
  @GetMapping("/{stockCode}/price")
  public ResponseEntity<PriceView> getPrice(
      @Parameter(description = "종목 코드", example = "005930") @PathVariable String stockCode) {
    PriceView response = stockService.getPrice(stockCode);
    return ResponseEntity.ok(response);
  }

  @Operation(summary = "거래량 순위 조회", description = "거래량 기준 주식 순위를 조회합니다")
  @GetMapping("/volume-rankings")
  public ResponseEntity<List<VolumeView>> getVolumeRankings() {
    List<VolumeView> response = stockService.getVolums();
    return ResponseEntity.ok(response);
  }

  @Operation(summary = "등락률 순위 조회", description = "등락률 기준 주식 순위를 조회합니다")
  @GetMapping("/change-rate-rankings")
  public ResponseEntity<List<ChangeRateView>> getChangeRates(
      @Parameter(description = "정렬 타입 (0: 상승률, 1: 하락률)", example = "0") @RequestParam(defaultValue = "0") String sortType) {
    List<ChangeRateView> response = stockService.getChangeRates(sortType);
    return ResponseEntity.ok(response);
  }

  @Operation(summary = "종목 상세정보 조회", description = "특정 종목 코드의 상세 정보를 조회합니다")
  @GetMapping("/{stockCode}/info")
  public ResponseEntity<StockInfoView> getStockInfo(
      @Parameter(description = "종목 코드", example = "005930") @PathVariable String stockCode) {
    StockInfoView response = stockService.getStockInfo(stockCode);
    return ResponseEntity.ok(response);
  }

  @Operation(summary = "종목명 검색", description = "종목명으로 검색하여 종목 코드와 이름을 조회합니다. name 파라미터가 없으면 전체 종목을 반환합니다.")
  @GetMapping("/search")
  public ResponseEntity<List<StockSearchView>> searchByName(
      @Parameter(description = "검색할 종목명 (선택사항)", example = "삼성") @RequestParam(required = false) String name) {
    List<StockSearchView> response = stockService.searchByName(name);
    return ResponseEntity.ok(response);
  }
}
