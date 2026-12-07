package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.request;

import lombok.*;
import org.springframework.util.StringUtils;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

@NoArgsConstructor
@Getter
@ToString
@EqualsAndHashCode
public class PageableRequestRest {

    @Min(value = 0, message = "Page must not be negative number")
    private Integer page;

    @Min(value = 5, message = "Size cannot be less than 5")
    @Max(value = 60, message = "Size cannot be larger than 60")
    private Integer size;

    private String column;
    private String soft;

    public void setPage(Integer page) {
        this.page = page != null ? page : 0;
    }

    public void setSize(Integer size) {
        this.size = size != null ? size : 10;
    }

    public void setColumn(String column) {
        this.column = StringUtils.hasText(column) ? column : "id";
    }

    public void setSoft(String soft) {
        this.soft = StringUtils.hasText(soft) ? soft : "desc";
    }
}
