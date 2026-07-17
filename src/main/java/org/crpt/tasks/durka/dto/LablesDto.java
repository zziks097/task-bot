package org.crpt.tasks.durka.dto;


import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class LablesDto {
    String alertname;

    String instance;
    String job;

    String landscape;
}
