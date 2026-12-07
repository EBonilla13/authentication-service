package com.auth.service_authentication.infrastructure.adapter.out.persistence.common;

import com.auth.service_authentication.application.dtos.in.PageDtoIn;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public final class PageableBuilder {

    private PageableBuilder(){}

    public static Pageable from(PageDtoIn pageDtoIn){

        Sort sort = pageDtoIn.isDescending()
                ? Sort.by(pageDtoIn.getColumn()).descending()
                : Sort.by(pageDtoIn.getColumn()).ascending();

        return org.springframework.data.domain.PageRequest.of(
                pageDtoIn.getPage(),
                pageDtoIn.getSize(),
                sort);
    }
}
