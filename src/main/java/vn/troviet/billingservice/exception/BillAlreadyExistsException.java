package vn.troviet.billingservice.exception;

import vn.troviet.billingservice.enums.ErrorCode;

public class BillAlreadyExistsException extends BusinessException {

    public BillAlreadyExistsException() {
        super(ErrorCode.BILL_ALREADY_EXISTS);
    }
}
