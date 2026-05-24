package com.firstclub.membership.exception;

public class ResourceNotFoundException extends MembershipException {

    public ResourceNotFoundException(String message) {
        super(404, message);
    }
}
