package org.crpt.tasks.durka.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AlertDto {
    String status;
    LablesDto labels;
    AnnotationsDto annotations;

    String startsAt;
}
