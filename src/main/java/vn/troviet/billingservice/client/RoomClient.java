package vn.troviet.billingservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vn.troviet.billingservice.dto.response.ApiResponse;
import vn.troviet.billingservice.dto.response.RoomRatesResponse;

@FeignClient(name = "room-service")
public interface RoomClient {

    @GetMapping("/api/v1/rooms/{id}")
    ApiResponse<RoomRatesResponse> findById(@PathVariable("id") UUID id);
}
