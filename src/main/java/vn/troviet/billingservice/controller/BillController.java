package vn.troviet.billingservice.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.troviet.billingservice.dto.request.CreateBillRequest;
import vn.troviet.billingservice.dto.response.ApiResponse;
import vn.troviet.billingservice.dto.response.BillResponse;
import vn.troviet.billingservice.service.BillService;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    private final BillService service;

    public BillController(BillService service) {
        this.service = service;
    }

    @GetMapping
    public ApiResponse<List<BillResponse>> findAll(@AuthenticationPrincipal Jwt jwt) {
        return ApiResponse.success(service.findAll(UUID.fromString(jwt.getSubject()), "LANDLORD".equals(jwt.getClaimAsString("role"))));
    }

    @GetMapping("/{id}")
    public ApiResponse<BillResponse> findById(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        return ApiResponse.success(service.findById(id, UUID.fromString(jwt.getSubject()), "LANDLORD".equals(jwt.getClaimAsString("role"))));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BillResponse>> create(@Valid @RequestBody CreateBillRequest request,
                                                           @AuthenticationPrincipal Jwt jwt) {
        var bill = service.create(request, UUID.fromString(jwt.getSubject()));
        return ResponseEntity.created(URI.create("/api/v1/bills/" + bill.id())).body(ApiResponse.success(bill));
    }
}
