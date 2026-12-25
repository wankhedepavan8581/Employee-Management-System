package com.ems.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.dto.DashboardResponseDto;
import com.ems.service.DashboardService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {


    private final DashboardService dashboardService;



    /*
     * Get Dashboard Summary.
     *
     * GET:
     * /api/dashboard/summary
     */
    @GetMapping("/summary")
    public ResponseEntity<DashboardResponseDto> getDashboardSummary() {


        return ResponseEntity.ok(
                dashboardService.getDashboardSummary()
        );

    }

}