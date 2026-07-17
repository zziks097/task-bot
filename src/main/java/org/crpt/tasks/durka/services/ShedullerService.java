package org.crpt.tasks.durka.services;

import io.kubernetes.client.openapi.ApiException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ShedullerService {

    private final TelegramBot telegramBot;
    private final LogsService logsService;
    private final SheetsService sheetsService;

    @Value("${logs.enableScale}")
    boolean ENABLE_SCALE_HBASE_ARCHIVATOR;
    @Value("${logs.cis.up}")
    int COUNT_REPLICAS_CIS_UP;
    @Value("${logs.cis.down}")
    int COUNT_REPLICAS_CIS_DOWN;
    @Value("${logs.history.up}")
    int COUNT_REPLICAS_HISTORY_UP;
    @Value("${logs.history.down}")
    int COUNT_REPLICAS_HISTORY_DOWN;



    private Long chatId = new Long(-863095642);

    @Scheduled(cron = "0 0 20 * * *")
    public void scaleUP()  {
        if (ENABLE_SCALE_HBASE_ARCHIVATOR) {
            try {
                logsService.scaleHbaseArchiveCis("hbase-archive-marker-cis", COUNT_REPLICAS_CIS_UP);
                telegramBot.sendMessage(chatId, "Приступаю к скейлингу архиватора hbase-archive-marker-cis до 30 подов");
            } catch (ApiException e) {
                System.out.println(e.getResponseBody());
                telegramBot.sendMessage(chatId, "Произошла ошибка скейла вверх hbase-archive-marker-cis");
            }

            try {
                logsService.scaleHbaseArchiveCis("hbase-archive-marker-history", COUNT_REPLICAS_HISTORY_UP);
                telegramBot.sendMessage(chatId, "Приступаю к скейлингу архиватора hbase-archive-marker-history до 20 подов");
            } catch (ApiException e) {
                System.out.println(e.getResponseBody());
                telegramBot.sendMessage(chatId, "Произошла ошибка скейла вверх hbase-archive-marker-history");
            }
        }
    }

    @Scheduled(cron = "0 0 5 * * *")
    public void scaleDOWN()  {
        if (ENABLE_SCALE_HBASE_ARCHIVATOR) {
            try {
                logsService.scaleHbaseArchiveCis("hbase-archive-marker-cis", COUNT_REPLICAS_CIS_DOWN);
                telegramBot.sendMessage(chatId, "Приступаю к скейлингу архиватора hbase-archive-marker-cis до 10 подов");
            } catch (ApiException e) {
                System.out.println(e.getResponseBody());
                telegramBot.sendMessage(chatId, "Произошла ошибка скейла вниз hbase-archive-marker-cis");
            }

            try {
                logsService.scaleHbaseArchiveCis("hbase-archive-marker-history", COUNT_REPLICAS_HISTORY_DOWN);
                telegramBot.sendMessage(chatId, "Приступаю к скейлингу архиватора hbase-archive-marker-history до 10 подов");
            } catch (ApiException e) {
                System.out.println(e.getResponseBody());
                telegramBot.sendMessage(chatId, "Произошла ошибка скейла вниз hbase-archive-marker-history");
            }
        }
    }


    @Scheduled(cron = "0 0 21 L * *")
    public void writeSheet()  {
        try {
            sheetsService.writeSheet();
            telegramBot.sendMessage(chatId,"Я заполнил график, проверьте!");
        } catch (Exception e){
            System.out.println(e.getMessage());
            telegramBot.sendMessage(chatId,"Что то пошло нет так при обновлении графика");
        }


    }
}
