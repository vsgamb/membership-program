package com.firstclub.membership.exception;

public class ConflictException extends MembershipException {

    public ConflictException(String message) {
        super(409, message);
    }
}
