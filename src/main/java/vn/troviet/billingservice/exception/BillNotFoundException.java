package vn.troviet.billingservice.exception;

import vn.troviet.billingservice.enums.ErrorCode;

public class BillNotFoundException extends BusinessException {

    public BillNotFoundException() {
        super(ErrorCode.BILL_NOT_FOUND);
    }
}
