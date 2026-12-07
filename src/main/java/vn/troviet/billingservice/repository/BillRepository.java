package vn.troviet.billingservice.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.troviet.billingservice.entity.Bill;

public interface BillRepository extends JpaRepository<Bill, UUID> {

    List<Bill> findByOwnerAccountIdOrderByBillingMonthDescIdAsc(UUID accountId);

    List<Bill> findByTenantAccountIdOrderByBillingMonthDescIdAsc(UUID accountId);

    Optional<Bill> findByIdAndOwnerAccountId(UUID id, UUID accountId);

    Optional<Bill> findByIdAndTenantAccountId(UUID id, UUID accountId);

    boolean existsByContractIdAndBillingMonth(UUID contractId, LocalDate billingMonth);
}
