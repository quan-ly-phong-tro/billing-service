package vn.troviet.billingservice.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bills")
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "contract_id", nullable = false)
    private UUID contractId;

    @Column(name = "owner_account_id", nullable = false, updatable = false)
    private UUID ownerAccountId;

    @Column(name = "tenant_account_id", nullable = false, updatable = false)
    private UUID tenantAccountId;

    @Column(name = "billing_month", nullable = false)
    private LocalDate billingMonth;

    @Column(name = "electricity_units", nullable = false)
    private int electricityUnits;

    @Column(name = "water_units", nullable = false)
    private int waterUnits;

    @Column(nullable = false, precision = 22, scale = 0)
    private BigDecimal total;

    protected Bill() {
    }

    public Bill(UUID contractId, UUID ownerAccountId, UUID tenantAccountId, LocalDate billingMonth,
                int electricityUnits, int waterUnits, BigDecimal total) {
        this.contractId = contractId;
        this.ownerAccountId = ownerAccountId;
        this.tenantAccountId = tenantAccountId;
        this.billingMonth = billingMonth;
        this.electricityUnits = electricityUnits;
        this.waterUnits = waterUnits;
        this.total = total;
    }

    public UUID getId() {
        return id;
    }

    public UUID getContractId() {
        return contractId;
    }

    public LocalDate getBillingMonth() {
        return billingMonth;
    }

    public int getElectricityUnits() {
        return electricityUnits;
    }

    public int getWaterUnits() {
        return waterUnits;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
