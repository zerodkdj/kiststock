package com.example.kispstock.infra.kis;

import com.example.kispstock.application.LoadStockPort;
import com.example.kispstock.application.view.ChangeRateView;
import com.example.kispstock.application.view.PriceView;
import com.example.kispstock.application.view.StockInfoView;
import com.example.kispstock.application.view.VolumeView;
import com.example.kispstock.infra.kis.request.ChangeRateRequest;
import com.example.kispstock.infra.kis.request.PriceRequest;
import com.example.kispstock.infra.kis.request.StockInfoRequest;
import com.example.kispstock.infra.kis.request.VolumeRequest;
import com.example.kispstock.infra.kis.response.ChangeRateResponse;
import com.example.kispstock.infra.kis.response.StockApiResponse;
import com.example.kispstock.infra.kis.response.StockApiResponseAll;
import com.example.kispstock.infra.kis.response.PriceResponse;
import com.example.kispstock.infra.kis.response.StockInfoResponse;
import com.example.kispstock.infra.kis.response.VolumeResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KisAdapter implements LoadStockPort {

  private final KisClient kisClient;

  @Override
  public PriceView getPrice(String stockCode) {
    PriceRequest request = PriceRequest.defaultRequest();
    StockApiResponse<PriceResponse> response = kisClient.getPrice(
        request.getTrId(),
        request.getFidCondMrktDivCode(),
        stockCode
    );
    return PriceView.builder()
        .price(response.getOutput().getStckOprc())
        .changeAmount(response.getOutput().getPrdyVrss())
        .changeRate(response.getOutput().getPrdyCtrt())
        .build();
  }

  @Override
  public List<VolumeView> getVolums() {
    VolumeRequest request = VolumeRequest.defaultRequest();
    StockApiResponseAll<VolumeResponse> response = kisClient.getVolums(
        request.getTrId(), request.toQueryMap());
    return response.getOutput().stream().map(volum ->
        VolumeView.builder()
            .name(volum.getHtsKorIsnm())
            .price(volum.getStckPrpr())
            .volume(volum.getAcmlVol())
            .changeAmount(volum.getPrdyVrss())
            .rateofChange(volum.getPrdyCtrt())
            .stockCode(volum.getMkscShrnIscd())
            .build()
    ).toList();
  }

  @Override
  public List<ChangeRateView> getChageRates(String sortType) {
    ChangeRateRequest request = ChangeRateRequest.builder()
        .fidRankSortClsCode(sortType)
        .build();
    StockApiResponseAll<ChangeRateResponse> response = kisClient.getChangeRates(request.getTrId(),
        request.toQueryMap());
    return response.getOutput().stream().map(volum ->
        ChangeRateView.builder()
            .name(volum.getHtsKorIsnm())
            .price(volum.getStckPrpr())
            .rateofChange(volum.getPrdyCtrt())
            .stockCode(volum.getStckShrnIscd())
            .build()
    ).toList();
  }

  @Override
  public StockInfoView getStockInfo(String stockCode) {
    StockInfoRequest request = StockInfoRequest.of(stockCode);
    StockApiResponse<StockInfoResponse> response = kisClient.getStockInfo(
        request.getTrId(),
        request.toQueryMap()
    );
    StockInfoResponse output = response.getOutput();
    return StockInfoView.builder()
        .stockCode(output.getPdno())
        .stockName(output.getPrdtName())
        .stockNameAbbr(output.getPrdtAbrvName())
        .marketId(output.getMketIdCd())
        .listedShares(output.getLstgStqt())
        .industryCode(output.getStdIdstClsfCd())
        .industryName(output.getStdIdstClsfCdName())
        .kospi200Item(output.getKospi200ItemYn())
        .todayClosePrice(output.getThdtClpr())
        .yesterdayClosePrice(output.getBfdyClpr())
        .adminItem(output.getAdmnItemYn())
        .tradingStop(output.getTrStopYn())
        .build();
  }
}
