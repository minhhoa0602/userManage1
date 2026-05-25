package com.example.usermanager.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@AllArgsConstructor
@Setter
@NoArgsConstructor
public class ApplicationException extends RuntimeException {
    private int code;
    private int http;

    public ApplicationException(int code, int http, String message) {
        super(message);
        this.code = code;
        this.http = http;
    }


}
