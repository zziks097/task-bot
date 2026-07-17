package org.crpt.tasks.durka.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.util.ArrayList;

@Data
@RequiredArgsConstructor
public class VMalertDTO {
    String status;
    ArrayList<AlertDto> alerts;
}
