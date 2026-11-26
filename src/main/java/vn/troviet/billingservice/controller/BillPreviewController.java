package vn.troviet.billingservice.controller;

import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.troviet.billingservice.dto.response.ApiResponse;
import vn.troviet.billingservice.dto.response.BillPreviewResponse;
import vn.troviet.billingservice.service.BillPreviewService;

@RestController
@RequestMapping("/api/v1/bills/previews")
public class BillPreviewController {

    private final BillPreviewService service;

    public BillPreviewController(BillPreviewService service) {
        this.service = service;
    }

    @GetMapping("/{contractId}")
    public ApiResponse<BillPreviewResponse> findByContractId(@PathVariable UUID contractId) {
        return ApiResponse.success(service.findByContractId(contractId));
    }
}
