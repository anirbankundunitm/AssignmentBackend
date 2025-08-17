package com.Backend.Backend.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDto<T> implements Serializable {

    private ResponseStatus status;

    private ResponseMessage message;

    @JsonProperty("data")
    private T payload;

    public ResponseDto(ResponseStatus ok, String employee_deleted_successfully) {

    }
}