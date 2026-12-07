package vn.troviet.billingservice.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import vn.troviet.billingservice.client.ContractClient;
import vn.troviet.billingservice.dto.response.BillPreviewResponse;
import vn.troviet.billingservice.dto.response.ContractReferenceResponse;

@Service
public class BillPreviewService {

    private final ContractClient contractClient;

    public BillPreviewService(ContractClient contractClient) {
        this.contractClient = contractClient;
    }

    public BillPreviewResponse findByContractId(UUID contractId) {
        ContractReferenceResponse contract = contractClient.findById(contractId).data();
        return new BillPreviewResponse(contract.id(), contract.roomId(), contract.monthlyRent(),
                contract.electricityUnitPrice(), contract.waterUnitPrice());
    }
}
