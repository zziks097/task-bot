package org.crpt.tasks.durka.services;

import lombok.extern.slf4j.Slf4j;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.nuxeo.onedrive.client.OneDriveAPI;
import org.nuxeo.onedrive.client.OneDriveAPIException;
import org.nuxeo.onedrive.client.OneDriveBusinessAPI;
import org.nuxeo.onedrive.client.OneDriveFile;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class OverTimeService {

    Map<String, String> allNicks = new HashMap<>(){{
        put("Шивыкин Михаил", "@Mishgan72");
        put("Джиганте Кирилл", "@kdgigante");
        put("Елисеев Валерий", "@CaptainJaack");
        put("Хинды Дарья", "@di1emma");
        put("Коробейников Максим", "@Shamaxn");
        put("Вицина Игорь", "@vitsigor");
    }};

    Map<String, String> allName = new HashMap<>(){{
        put("Mishgan72", "Шивыкин Михаил");
        put("kdgigante", "Джиганте Кирилл");
        put("CaptainJaack", "Елисеев Валерий");
        put("di1emma", "Хинды Дарья");
        put("Shamaxn", "Коробейников Максим");
        put("vitsigor", "Вицина Игорь");
    }};

    public String getOverTime(String username) throws IOException {

        StringBuilder stringBuilder = new StringBuilder();
    try


    {
        File file = new File("/Users/k.dzhigante/Downloads/Telegram Desktop/Плановые переработки.xlsx");
        Calendar calendar = Calendar.getInstance();
        int mounth = calendar.get(Calendar.MONTH);
        log.info ("Месяц:" +mounth);
        XSSFWorkbook myExcelBook = new XSSFWorkbook(new FileInputStream(file));

        XSSFSheet myExcelSheet = myExcelBook.getSheet("Сентябрь Компенсации");


        for (int i = 0; i<myExcelSheet.getLastRowNum(); i++) {
            XSSFRow row = myExcelSheet.getRow(i);

            if (row.getCell(0).getStringCellValue().equals(allName.get(username))){
                int lastIndex = row.getLastCellNum();
                int remaind = (int)Math.round(row.getCell(lastIndex-1).getNumericCellValue());
                int spent = (int)Math.round(row.getCell(lastIndex-2).getNumericCellValue());
                int earned = (int)Math.round(row.getCell(lastIndex-3).getNumericCellValue());

               stringBuilder.append(row.getCell(0).getStringCellValue()).append("\nОстаток ").append(remaind).append("\nПотрачено в месяце ").append(spent).append("\nЗаработано часов ").append(earned);
            }

        }

    }catch (Exception e) {
        log.error(e.getMessage());
    }
        downloadFile();
    return stringBuilder.toString();
    }

    public void downloadFile() throws IOException {
        OneDriveAPI api = new OneDriveBusinessAPI("https://drive.crpt.ru/","Y8vv+nC6vFVcTshmWTnUf7SZPp5xFgopEY9jjmynZzk=:Bru/lz3Z5SQJC4M+PFKYHc7PeK84d0JmQ80v6ynGHgo=");
        OneDriveFile file = new OneDriveFile(api,"411772997");
        InputStream stream = file.download();
       FileOutputStream outputStream = new FileOutputStream("result.xlsx");
        byte[] buffer = new byte[1000];
        while (stream.available() > 0) //пока есть еще непрочитанные байты
        {
            // прочитать очередной блок байт в переменную buffer и реальное количество в count
            int count = stream.read(buffer);
            outputStream.write(buffer, 0, count); //записать блок(часть блока) во второй поток
        }

        stream.close(); //закрываем оба потока. Они больше не нужны.
        outputStream.close();
    }
}
