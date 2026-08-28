package com.tek.serviceinventory.commons;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@Builder
@RequiredArgsConstructor
@AllArgsConstructor
public class CommonResponse {
    private HttpStatus httpStatus;
    private int statusCode;
    private Object data;

}
