package com.auth.service_authentication.application.dtos.in;

import java.util.Objects;

public final class PageDtoIn {

    private final int page;
    private final int size;
    private final String column;
    private final boolean descending;

    public PageDtoIn(int page, int size, String column, boolean descending) {
        this.page = page;
        this.size = size;
        this.column = column;
        this.descending = descending;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }

    public String getColumn() {
        return column;
    }

    public boolean isDescending() {
        return descending;
    }

    @Override
    public String toString() {
        return "PageDtoIn{" +
                "page=" + page +
                ", size=" + size +
                ", column='" + column + '\'' +
                ", descending=" + descending +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        PageDtoIn pageDtoIn = (PageDtoIn) object;
        return page == pageDtoIn.page && size == pageDtoIn.size && descending == pageDtoIn.descending && Objects.equals(column, pageDtoIn.column);
    }

    @Override
    public int hashCode() {
        return Objects.hash(page, size, column, descending);
    }
}
