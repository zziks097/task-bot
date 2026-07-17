package org.crpt.tasks.durka.utils;


import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;

import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.UpdateValuesResponse;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.GeneralSecurityException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Year;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Component
public class GoogleAuthorizeUtil {

    public static GoogleCredentials authorize() throws IOException, GeneralSecurityException {
        InputStream in = GoogleAuthorizeUtil.class.getResourceAsStream("/credentials.json");


        List<String> scopes = Arrays.asList(SheetsScopes.SPREADSHEETS);
        GoogleCredentials googleCredentials = GoogleCredentials.fromStream(in).createScoped(scopes);



        return googleCredentials;
    }

    private  Sheets getSheetsService() throws IOException, GeneralSecurityException {
        GoogleCredentials googleCredentials = GoogleAuthorizeUtil.authorize();
        return new Sheets.Builder(GoogleNetHttpTransport.newTrustedTransport(), JacksonFactory.getDefaultInstance(), new HttpCredentialsAdapter(googleCredentials)).setApplicationName("Dejurstva-app1").build();
    }

    public Map<Object, Object> getDataFromSheet() throws GeneralSecurityException, IOException {
        // Build a new authorized API client service.
        final String spreadsheetId = "10JyB6VY0M7SQ7q8UT9DJCNqrFgvlEwTz4Ss-czza3QA";
        final String range = "Процессинг/Ядро/Hbase!A1:AC";
        Sheets service = getSheetsService();

        ValueRange response = service.spreadsheets().values().get(spreadsheetId, range).execute();

        List<List<Object>> values = response.getValues();
        Map<Object, Object> storeDataFromGoogleSheet = new HashMap<>();
        List<Object> time = values.get(0);
        List<Object> username = values.get(1);
        if (values == null || values.isEmpty()) {
            System.out.println("No data found.");
        } else {
            for (int i =0; i< time.size(); i++){
                storeDataFromGoogleSheet.put(time.get(i),username.get(i));

            }
        }
        return storeDataFromGoogleSheet;
    }

        public void writeSheet(String UserOnSaturday) throws IOException, GeneralSecurityException {
            final String spreadsheetId = "10JyB6VY0M7SQ7q8UT9DJCNqrFgvlEwTz4Ss-czza3QA";
            Sheets service = getSheetsService();
            ValueRange body = new ValueRange()
                    .setValues(Arrays.asList(
                            getDates(),
                            getFirstEngineer(UserOnSaturday),
                            getSecondEngineer(UserOnSaturday)));

            UpdateValuesResponse result = service.spreadsheets().values()
                    .update(spreadsheetId, "Test!A1", body)
                    .setValueInputOption("RAW")
                    .execute();

        }

        private List<Object> getDates() {
            List<Object> dates = new ArrayList<>();
            dates.add("Дежурный");
            LocalDate ld = LocalDate.now().plusDays(1);
            do {
                dates.add(ld.format(DateTimeFormatter.ofPattern("dd-MM-uuuu")));
                ld = ld.plusDays(1);

            } while (ld.getDayOfMonth() > 1);
            return dates;
        }

        private List<Object> getFirstEngineer(String UserOnSaturday){
        List<Object> firstEngineers = new ArrayList<>();
        String firstSUNDAY;
        firstEngineers.add("1-й пилот");
        LocalDate ld = LocalDate.now().plusDays(1);
        String firstSATURDAY = UserOnSaturday;
        if (firstSATURDAY.equals("Коробейников Максим")) {
            firstSUNDAY = "Джиганте Кирилл";
        }else {
            firstSUNDAY = "Елисеев Валерий";
        }


        do {
            DayOfWeek day =ld.getDayOfWeek();
            if (day.getValue()==1){
                firstEngineers.add("Джиганте Кирилл");
            }
            if (day.getValue()==2){
                firstEngineers.add("Коробейников Максим");
            }
            if (day.getValue()==3){
                firstEngineers.add("Шивыкин Михаил");
            }
            if (day.getValue()==4){
                firstEngineers.add("Елисеев Валерий");
            }
            if (day.getValue()==5){
                firstEngineers.add("Хинды Дарья");
            }
            if (day.getValue()==6){
                if (!firstSATURDAY.equals("Коробейников Максим")) {
                    firstEngineers.add("Коробейников Максим");
                    firstSATURDAY="Коробейников Максим";
                } else {
                    firstEngineers.add("Шивыкин Михаил");
                    firstSATURDAY="Шивыкин Михаил";
                }
            }

            if (day.getValue()==7){
                if (!firstSUNDAY.equals("Джиганте Кирилл")) {
                    firstEngineers.add("Джиганте Кирилл");
                    firstSUNDAY="Джиганте Кирилл";
                }else {
                    firstEngineers.add("Елисеев Валерий");
                    firstSUNDAY="Елисеев Валерий";
                }
            }

            ld = ld.plusDays(1);

        } while (ld.getDayOfMonth() > 1);
        return firstEngineers;
        }


    private List<Object> getSecondEngineer(String UserOnSaturday){
        List<Object> firstEngineers = new ArrayList<>();
        firstEngineers.add("2-й пилот");
        LocalDate ld = LocalDate.now().plusDays(1);
        String firstSATURDAY;
        String firstSUNDAY = UserOnSaturday;
        if (firstSUNDAY.equals("Коробейников Максим")) {
            firstSATURDAY="Джиганте Кирилл";
        } else {
            firstSATURDAY="Елисеев Валерий";
        }


        do {
            DayOfWeek day =ld.getDayOfWeek();
            if (day.getValue()==1){
                firstEngineers.add("Елисеев Валерий");
            }
            if (day.getValue()==2){
                firstEngineers.add("Шивыкин Михаил");
            }
            if (day.getValue()==3){
                firstEngineers.add("Хинды Дарья");
            }
            if (day.getValue()==4){
                firstEngineers.add("Коробейников Максим");
            }
            if (day.getValue()==5){
                firstEngineers.add("Джиганте Кирилл");
            }
            if (day.getValue()==6){
                if (!firstSATURDAY.equals("Елисеев Валерий")) {
                    firstEngineers.add("Елисеев Валерий");
                    firstSATURDAY="Елисеев Валерий";
                } else {
                    firstEngineers.add("Джиганте Кирилл");
                    firstSATURDAY="Джиганте Кирилл";
                }
            }

            if (day.getValue()==7){
                if (!firstSUNDAY.equals("Шивыкин Михаил")) {
                    firstEngineers.add("Шивыкин Михаил");
                    firstSUNDAY="Шивыкин Михаил";
                }else {
                    firstEngineers.add("Коробейников Максим");
                    firstSUNDAY="Коробейников Максим";
                }
            }

            ld = ld.plusDays(1);

        } while (ld.getDayOfMonth() > 1);
        return firstEngineers;
    }




}


