package com.ems.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageResponseDto<T> {


    /*
     * Actual data content.
     *
     * Example:
     * List<EmployeeResponseDto>
     */
    private List<T> content;


    /*
     * Current page number.
     *
     * Starts from 0.
     */
    private int pageNumber;


    /*
     * Number of records per page.
     */
    private int pageSize;


    /*
     * Total records available.
     */
    private long totalElements;


    /*
     * Total number of pages.
     */
    private int totalPages;

}