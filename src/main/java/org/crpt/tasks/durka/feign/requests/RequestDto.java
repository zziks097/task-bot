package org.crpt.tasks.durka.feign.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.crpt.tasks.durka.feign.requests.es.BoolDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestDto {

    BoolDto query;
}
