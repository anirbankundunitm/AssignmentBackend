package com.Backend.Backend.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PagedResDto<T> implements Serializable {
    private T content;
    private int page;
    private int limit;
    private long size;
}
