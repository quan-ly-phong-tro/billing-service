CREATE TABLE bills (
    id UUID PRIMARY KEY,
    contract_id UUID NOT NULL,
    owner_account_id UUID NOT NULL,
    tenant_account_id UUID NOT NULL CHECK (tenant_account_id <> owner_account_id),
    billing_month DATE NOT NULL CHECK (EXTRACT(DAY FROM billing_month) = 1),
    electricity_units INTEGER NOT NULL CHECK (electricity_units >= 0),
    water_units INTEGER NOT NULL CHECK (water_units >= 0),
    total NUMERIC(22, 0) NOT NULL CHECK (total >= 0),
    CONSTRAINT bills_contract_month_key UNIQUE (contract_id, billing_month)
);

CREATE INDEX bills_owner_idx ON bills (owner_account_id, billing_month DESC, id);
CREATE INDEX bills_tenant_idx ON bills (tenant_account_id, billing_month DESC, id);
