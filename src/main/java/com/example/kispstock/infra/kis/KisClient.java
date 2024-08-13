package com.example.kispstock.infra.kis;

import com.example.kispstock.infra.kis.config.KisFeignConfig;
import com.example.kispstock.infra.kis.response.ChangeRateResponse;
import com.example.kispstock.infra.kis.response.StockApiResponse;
import com.example.kispstock.infra.kis.response.StockApiResponseAll;
import com.example.kispstock.infra.kis.response.PriceResponse;
import com.example.kispstock.infra.kis.response.StockInfoResponse;
import com.example.kispstock.infra.kis.response.VolumeResponse;
import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "kis-client", url = "${api.kis.url}", configuration = KisFeignConfig.class)
public interface KisClient {

  @GetMapping("/uapi/domestic-stock/v1/quotations/inquire-price")
  StockApiResponse<PriceResponse> getPrice(
      @RequestHeader("tr_id") String trId,
      @RequestParam("FID_COND_MRKT_DIV_CODE") String divCode,
      @RequestParam("FID_INPUT_ISCD") String stockCode
  );

  @GetMapping("/uapi/domestic-stock/v1/quotations/volume-rank")
  StockApiResponseAll<VolumeResponse> getVolums(
      @RequestHeader("tr_id") String trId,
      @RequestParam Map<String, String> params
  );

  @GetMapping("/uapi/domestic-stock/v1/ranking/fluctuation")
  StockApiResponseAll<ChangeRateResponse> getChangeRates(
      @RequestHeader("tr_id") String trId,
      @RequestParam Map<String, String> params
  );

  @GetMapping("/uapi/domestic-stock/v1/quotations/search-stock-info")
  StockApiResponse<StockInfoResponse> getStockInfo(
      @RequestHeader("tr_id") String trId,
      @RequestParam Map<String, String> params
  );
}
