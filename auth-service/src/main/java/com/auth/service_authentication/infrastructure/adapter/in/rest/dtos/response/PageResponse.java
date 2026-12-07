package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.util.List;

@RequiredArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public final class PageResponse<T> {

    private final List<T> content;
    private final int pageNumber;
    private final int sizeNumber;
    private final long totalElements;
    private final int totalPages;
    private final boolean isLast;

}
