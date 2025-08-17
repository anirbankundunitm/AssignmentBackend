package com.Backend.Backend.Dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ListDto {
    private String employeeId; // Auto-generated

    private String name;

    private String mobile;

    private String email;

    @JsonProperty("page")
    private int pageNumber = 0;

    @JsonProperty("limit")
    private int pageSize = 10;

    @JsonProperty("sort")
    private String orderBy = "dpNo";

    @JsonProperty("order")
    private String direction = "ASC";

}
