package vn.troviet.billingservice.mapper;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.UUID;

import org.springframework.stereotype.Component;
import vn.troviet.billingservice.dto.request.CreateBillRequest;
import vn.troviet.billingservice.dto.response.BillResponse;
import vn.troviet.billingservice.dto.response.ContractReferenceResponse;
import vn.troviet.billingservice.entity.Bill;

@Component
public class BillMapper {

    public Bill toEntity(CreateBillRequest request, ContractReferenceResponse contract, UUID ownerAccountId) {
        BigDecimal electricityCost = contract.electricityUnitPrice().multiply(BigDecimal.valueOf(request.electricityUnits()));
        BigDecimal waterCost = contract.waterUnitPrice().multiply(BigDecimal.valueOf(request.waterUnits()));
        BigDecimal total = contract.monthlyRent().add(electricityCost).add(waterCost);
        return new Bill(contract.id(), ownerAccountId, contract.tenantAccountId(), YearMonth.parse(request.billingMonth()).atDay(1),
                request.electricityUnits(), request.waterUnits(), total);
    }

    public BillResponse toResponse(Bill bill) {
        return new BillResponse(bill.getId(), bill.getContractId(), YearMonth.from(bill.getBillingMonth()).toString(),
                bill.getElectricityUnits(), bill.getWaterUnits(), bill.getTotal());
    }
}
