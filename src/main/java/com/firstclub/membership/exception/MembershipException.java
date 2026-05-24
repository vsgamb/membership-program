package com.firstclub.membership.exception;

public abstract class MembershipException extends RuntimeException {

    private final int statusCode;

    protected MembershipException(int statusCode, String message) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
