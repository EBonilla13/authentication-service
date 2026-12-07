package com.auth.service_authentication.application.dtos.out;


import java.util.List;
import java.util.Objects;

public class PagedDtoOut<T> {

    private final List<T> content;
    private final int pageNumber;
    private final int pageSize;
    private final long totalElements;
    private final int totalPages;
    private final boolean isLast;

    public PagedDtoOut(List<T> content, int pageNumber, int pageSize,
                       long totalElements, int totalPages, boolean isLast) {
        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.isLast = isLast;
    }

    public List<T> getContent() {
        return content;
    }

    public int getPageNumber() {
        return pageNumber;
    }

    public int getPageSize() {
        return pageSize;
    }

    public long getTotalElements() {
        return totalElements;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public boolean isLast() {
        return isLast;
    }

    @Override
    public String toString() {
        return "PagedDtoOut{" +
                "content=" + content +
                ", pageNumber=" + pageNumber +
                ", pageSize=" + pageSize +
                ", totalElements=" + totalElements +
                ", totalPages=" + totalPages +
                ", isLast=" + isLast +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        PagedDtoOut<?> that = (PagedDtoOut<?>) object;
        return pageNumber == that.pageNumber && pageSize == that.pageSize
                && totalElements == that.totalElements && totalPages == that.totalPages
                && isLast == that.isLast && Objects.equals(content, that.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, pageNumber, pageSize, totalElements, totalPages, isLast);
    }
}
