package com.practo.exceptionpackage;

import org.springframework.http.HttpStatus;

public class PractoAPIException extends Throwable {
    public PractoAPIException(HttpStatus httpStatus, String invalidJwtSignature) {
    }
}