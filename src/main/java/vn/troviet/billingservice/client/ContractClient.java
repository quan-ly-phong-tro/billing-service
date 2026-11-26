package vn.troviet.billingservice.client;

import java.util.UUID;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import vn.troviet.billingservice.dto.response.ApiResponse;
import vn.troviet.billingservice.dto.response.ContractReferenceResponse;

@FeignClient(name = "tenant-contract-service")
public interface ContractClient {

    @GetMapping("/api/v1/contracts/{id}")
    ApiResponse<ContractReferenceResponse> findById(@PathVariable("id") UUID id);
}
