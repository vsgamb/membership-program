package com.firstclub.membership.exception;

public class InvalidInputException extends MembershipException {

    public InvalidInputException(String message) {
        super(400, message);
    }
}
