package com.firstclub.membership.exception;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import java.util.Map;

@Provider
public class MembershipExceptionMapper implements ExceptionMapper<MembershipException> {

    @Override
    public Response toResponse(MembershipException exception) {
        return Response.status(exception.getStatusCode())
                .entity(Map.of("error", exception.getMessage()))
                .build();
    }
}
