package vn.troviet.billingservice.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import vn.troviet.billingservice.client.ContractClient;
import vn.troviet.billingservice.client.RoomClient;
import vn.troviet.billingservice.dto.response.BillPreviewResponse;
import vn.troviet.billingservice.dto.response.ContractReferenceResponse;
import vn.troviet.billingservice.dto.response.RoomRatesResponse;

@Service
public class BillPreviewService {

    private final ContractClient contractClient;
    private final RoomClient roomClient;

    public BillPreviewService(ContractClient contractClient, RoomClient roomClient) {
        this.contractClient = contractClient;
        this.roomClient = roomClient;
    }

    public BillPreviewResponse findByContractId(UUID contractId) {
        ContractReferenceResponse contract = contractClient.findById(contractId).data();
        RoomRatesResponse rates = roomClient.findById(contract.roomId()).data();
        return new BillPreviewResponse(contract.id(), rates.id(), rates.monthlyRent(),
                rates.electricityUnitPrice(), rates.waterUnitPrice());
    }
}
