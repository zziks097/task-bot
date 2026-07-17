package org.crpt.tasks.durka.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class FulllDto {

    String username;

    String nickname;

    String summary;

    String description;

    String jirakey;

}
