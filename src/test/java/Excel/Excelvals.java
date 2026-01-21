package Excel;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import Locators.Locators;
import driver.DriverSetup;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;

public class Excelvals {
    public static String data;
    private static XSSFWorkbook read;
    static String path = "C:/Users/2457219/IdeaProjects/MiniProject/src/test/java/Excel/input.xlsx";

    //reading data from excel
    public static String getData()throws IOException{
        FileInputStream file = new FileInputStream(path);
        read = new XSSFWorkbook(file);
        XSSFSheet sheet = read.getSheetAt(0);
        data = sheet.getRow(1).getCell(0).toString();
        return data;
    }

    //writing data to excel
    public static void writeData(int value)throws IOException{
        FileInputStream file = new FileInputStream(path);
        read = new XSSFWorkbook(file);
        XSSFSheet sheet = read.getSheetAt(0);
        XSSFRow rows = sheet.getRow(1);

        for(int i=1;i<3;i++){
            rows.createCell(i).setCellValue(value);
        }
        file.close();
        FileOutputStream fs = new FileOutputStream(path);
        read.write(fs);
        fs.close();
        read.close();
    }
}
