package com.auth.service_authentication.infrastructure.adapter.in.rest.mappers;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import com.auth.service_authentication.application.dtos.out.PagedDtoOut;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request.PageableRequestRest;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.PageResponse;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.function.Function;
import java.util.stream.Collectors;

@NoArgsConstructor
@Component
public class PageMapperRest {

    public PageDtoIn pageDtoIn(PageableRequestRest pageableRequest){
        return new PageDtoIn(
                pageableRequest.getPage(),
                pageableRequest.getSize(),
                pageableRequest.getColumn(),
                pageableRequest.getSoft().equals("desc")
        );
    }

    public <E, D> PageResponse<D> map(
            PagedDtoOut<E> pagedDtoOut,
            Function<E, D> mapper){

        return new PageResponse<>(
                pagedDtoOut.getContent().
                        stream()
                        .map(mapper)
                        .collect(Collectors.toList()),
                pagedDtoOut.getPageNumber(),
                pagedDtoOut.getPageSize(),
                pagedDtoOut.getTotalElements(),
                pagedDtoOut.getTotalPages(),
                pagedDtoOut.isLast()
        );
    }
}
