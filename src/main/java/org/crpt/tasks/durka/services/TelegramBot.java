package org.crpt.tasks.durka.services;

import io.kubernetes.client.openapi.ApiException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.crpt.tasks.durka.configs.BotConfig;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Component
@RequiredArgsConstructor
@Slf4j
public class TelegramBot extends TelegramLongPollingBot {
    private final BotConfig botConfig;

    private final LogsService logsService;

    private final SheetsService sheetsService;

    private final OverTimeService overTimeService;

    private final BillingService billingService;

    Boolean execScale = false;
    String component = "";

    Long chatId = -863095642L;

    @Override
    public String getBotUsername() {
        return botConfig.getBotName();
    }

    @Override
    public String getBotToken() {
        return botConfig.getBotToken();
    }

    @Override
    public void onUpdateReceived(Update update) {
        if(update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            long chat_id = update.getMessage().getChatId();
            log.info(String.valueOf(chat_id));

            if (messageText.equals("/test")) {
                try {
                    sheetsService.writeSheet();
                } catch (GeneralSecurityException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                sendMessage(chatId, "write in sheet");

            }

            if (messageText.equals("/overTime")) {
                String username = update.getMessage().getFrom().getUserName();
                log.info("Username " + username);


                try {
                    sendMessage(chatId, overTimeService.getOverTime(username));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

            }

            if (messageText.startsWith("/sync")) {
                String[] parts = messageText.split(" ");
                String contract = parts[1];
                Long contractId = Long.parseLong(contract);
                Map<Integer,String> resp = billingService.syncInOnyma(contractId);
                if (resp.containsKey(0)) {
                    sendMessage(chat_id, "Лицевой счет " + contract + " засинхронизирован");
                } else
                {sendMessage(chat_id, "Получена ошибка:\n" +resp.get(null));
                };


            }

            if (messageText.equals("/dateTest")) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu");
                LocalDate localDate = LocalDate.now();

                try {
                    sendMessage(chatId,sheetsService.getUsernameByDate(localDate.format(formatter)));
                } catch (GeneralSecurityException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            if (messageText.equals("/generateGrafic")){
                try {
                    sheetsService.writeSheet();
                    sendMessage(chatId,"Я заполнил график, проверьте!");
                } catch (Exception e){
                    e.printStackTrace();
                    sendMessage(chatId,"Что то пошло нет так при обновлении графика");
                    }
            }

            if (messageText.equals("/scale")) {
                sendMessage(chatId, "Введи название компонента для rtng-prod01");
                execScale=true;
            }
            if (execScale & checkTextComponent(messageText)){
                component = messageText;
                sendMessage(chatId,"Какое количество подов нужно?");
                log.info("Выбран компонент для скейлинга " +component);
            } else {
                log.info("Введен не компонент");
            }
            if (execScale & !component.isEmpty() & checkInt(messageText))  {
                try {
                    logsService.scaleHbaseArchiveCis(component, Integer.parseInt(messageText));
                    component="";
                    execScale=false;
                    sendMessage(chatId, component +" заскейлен до " + messageText);
                } catch (ApiException e) {
                    sendMessage(chatId,"Что-то пошло не так");
                    throw new RuntimeException(e);

                }
            }
        }

        }

    public void sendMessage(Long chatId, String textToSend){
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(String.valueOf(chatId));
        sendMessage.setText(textToSend);
        sendMessage.enableHtml(true);
//        sendMessage.enableMarkdown(true);

        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {

        }
    }

    private boolean checkTextComponent(String text){
        List<String> components = List.of("block-document-processor","crossborder-api","crossborder-processor","crossborder-orchestrator","permit-document-receiver","permit-document-processor","egais-adapter","remark-processor","lk-receipt-processor","doc-surplus-api","doc-surplus-processor","code-cancellation-processor","inn-holding-api","furs-router","furs-individ-document-receiver","furs-individ-document-processor","furs-introduce-processor","furs-crossborder-processor","furs-crossborder-orchestrator","quality-report-processor-2","keg-processor","mutations-enricher","cis-search","gray-zone-processor","manual-fix-processor","vsd-processor","hbase-archive-marker-cis","hbase-archive-marker-history");
        return components.contains(text);
    }

    private boolean checkInt(String text) {
       return StringUtils.isNumeric(text);
    }

    }

