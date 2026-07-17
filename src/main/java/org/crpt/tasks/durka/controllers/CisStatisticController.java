package org.crpt.tasks.durka.controllers;

import lombok.RequiredArgsConstructor;
import org.crpt.tasks.durka.dto.StatisticDto;
import org.crpt.tasks.durka.services.StatisticService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cis/statistic")
public class CisStatisticController {

    private final StatisticService statisticService;

    @GetMapping
    public ResponseEntity<StatisticDto> getStatistic(){
        return ResponseEntity.ok().body(statisticService.getStatistic());
    }
}
