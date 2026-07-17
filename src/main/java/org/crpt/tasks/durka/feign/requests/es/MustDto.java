package org.crpt.tasks.durka.feign.requests.es;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MustDto {

    ArrayList<TermDto> must;
}
