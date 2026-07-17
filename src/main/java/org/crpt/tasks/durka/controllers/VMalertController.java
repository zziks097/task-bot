package org.crpt.tasks.durka.controllers;

import io.kubernetes.client.openapi.ApiException;
import lombok.RequiredArgsConstructor;
import org.crpt.tasks.durka.configs.BotConfig;
import org.crpt.tasks.durka.configs.LogsConfig;
import org.crpt.tasks.durka.dto.AlertDto;
import org.crpt.tasks.durka.dto.FulllDto;
import org.crpt.tasks.durka.dto.VMalertDTO;
import org.crpt.tasks.durka.services.JiraService;
import org.crpt.tasks.durka.services.LogsService;
import org.crpt.tasks.durka.services.TelegramBot;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/vmalert/alert")
public class VMalertController {

    private final BotConfig botConfig;
//    private final LogsService logsService;
    private final JiraService jiraService;
    private final TelegramBot telegramBot;
    private final LogsService logsService;

    private Long chatId = new Long(-863095642);

    @Value("${app.createTasks}")
    private boolean ENABLE_CREATE_TASKS;

    @PostMapping
    public String getBody(@RequestBody AlertDto alertDto) throws GeneralSecurityException, IOException {
        if (ENABLE_CREATE_TASKS) {
        if (!alertDto.getStatus().equals("resolved")) { //TODO поменять на другое, которое приходит
//            logsService.getLogs();
            if (jiraService.checkOpenTasks(generateSummary(alertDto))) {
                telegramBot.sendMessage(chatId, "Задача с алертом " + alertDto.getLabels().getAlertname() + " не создана \n\rЗадача уже существует");
            } else {
                FulllDto fulllDto = jiraService.createIssue(alertDto);
                telegramBot.sendMessage(chatId,
                        fulllDto.getNickname() + "\n\rСоздана задача " + "<a href='https://jira.crpt.ru/browse/" + fulllDto.getJirakey() + "'>" + fulllDto.getJirakey() + "</a>" + "\n\r" + fulllDto.getSummary() + "\n\r" + fulllDto.getDescription());

            }
        }





        }
        return "";

    }
//    @GetMapping("/scale")
//    public void scale(){
//
//        try {
//            logsService.scaleHbaseArchiveUp();
//            telegramBot.sendMessage(chatId, "Вызван скейл вверх");
//        } catch (ApiException e) {
//            System.out.println(e.getResponseBody());
//        }
//
//    }
    private String generateSummary(AlertDto alertDto) {
        String alertDate = alertDto.getStartsAt();
        alertDate = alertDate.substring(0,19);
        return "[ALERT] " + alertDto.getLabels().getAlertname() + " " + alertDate;
    }
}



