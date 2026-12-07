package vn.troviet.billingservice.service;

import java.util.List;
import java.util.UUID;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.troviet.billingservice.client.ContractClient;
import vn.troviet.billingservice.dto.request.CreateBillRequest;
import vn.troviet.billingservice.dto.response.BillResponse;
import vn.troviet.billingservice.exception.BillAlreadyExistsException;
import vn.troviet.billingservice.exception.BillNotFoundException;
import vn.troviet.billingservice.mapper.BillMapper;
import vn.troviet.billingservice.repository.BillRepository;

@Service
public class BillService {

    private final BillRepository repository;
    private final ContractClient contractClient;
    private final BillMapper mapper;

    public BillService(BillRepository repository, ContractClient contractClient, BillMapper mapper) {
        this.repository = repository;
        this.contractClient = contractClient;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<BillResponse> findAll(UUID accountId, boolean landlord) {
        var bills = landlord ? repository.findByOwnerAccountIdOrderByBillingMonthDescIdAsc(accountId)
                : repository.findByTenantAccountIdOrderByBillingMonthDescIdAsc(accountId);
        return bills.stream().map(mapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public BillResponse findById(UUID id, UUID accountId, boolean landlord) {
        var bill = landlord ? repository.findByIdAndOwnerAccountId(id, accountId)
                : repository.findByIdAndTenantAccountId(id, accountId);
        return bill.map(mapper::toResponse).orElseThrow(BillNotFoundException::new);
    }

    public BillResponse create(CreateBillRequest request, UUID ownerAccountId) {
        var contract = contractClient.findById(request.contractId()).data();
        var bill = mapper.toEntity(request, contract, ownerAccountId);
        try {
            return mapper.toResponse(repository.saveAndFlush(bill));
        } catch (DataIntegrityViolationException exception) {
            if (repository.existsByContractIdAndBillingMonth(bill.getContractId(), bill.getBillingMonth())) {
                throw new BillAlreadyExistsException();
            }
            throw exception;
        }
    }
}
