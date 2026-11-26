package vn.troviet.billingservice.exception;

import vn.troviet.billingservice.enums.ErrorCode;

public final class UpstreamServiceException extends BusinessException {

    public UpstreamServiceException(ErrorCode errorCode) {
        super(errorCode);
    }
}
