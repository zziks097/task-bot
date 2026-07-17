package org.crpt.tasks.durka.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.crpt.tasks.durka.utils.GoogleAuthorizeUtil;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
@Service
public class SheetsService {

    @Autowired
    private GoogleAuthorizeUtil googleAuthorizeUtil;

    Map<String, String> allEngineers = new HashMap<>(){{
        put("Шивыкин Михаил", "m.shivykin");
        put("Джиганте Кирилл", "k.dzhigante");
        put("Елисеев Валерий", "v.eliseev");
        put("Коробейников Максим","m.korobeynikov");
        put("Вицина Игорь","i.vitsina");
        put("Хинды Дарья", "d.khindy");
    }};

    public Map<Object, Object> readDataFromGoogleSheet() throws GeneralSecurityException, IOException {



        return googleAuthorizeUtil.getDataFromSheet();
    }

    public void writeSheet() throws GeneralSecurityException, IOException {

        googleAuthorizeUtil.writeSheet(getUsernameByDate(getLastSATURDAY()));
    }


    public String getUsername() throws GeneralSecurityException, IOException {

        LocalDateTime localDate = LocalDateTime.now().plusHours(3);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu");
        String text = localDate.format(formatter);
        Map<Object, Object> shedule = readDataFromGoogleSheet();
        String user = shedule.get(text).toString();
        return allEngineers.get(user);
    }

    public String getUsernameByDate(String date) throws GeneralSecurityException, IOException {
        System.out.println(date);
        String dar = "30-11-2024";

        Map<Object, Object> shedule = readDataFromGoogleSheet();
        System.out.println(shedule.get(date).toString());
        return shedule.get(date).toString();
    }


    private String getLastSATURDAY() throws GeneralSecurityException, IOException {
        LocalDate localDate = LocalDate.now();
        DayOfWeek day = localDate.getDayOfWeek();;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-uuuu");

        if (day.getValue() ==6) {
            return localDate.format(formatter)  ;
        } else {

        do {
            localDate= localDate.minusDays(1);
            day= localDate.getDayOfWeek();
        } while (!(day.getValue() ==6));

        }


        return localDate.format(formatter)  ;

    }









}