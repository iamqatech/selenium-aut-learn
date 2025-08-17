package Util;

import com.google.common.annotations.VisibleForTesting;
import org.apache.poi.ss.usermodel.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

public class Utility {

     public static HttpURLConnection testConn ;
     protected String filePath;
     protected String cellData;


    public void VerifyLinks(String strUrl){
        try {
            URL url = new URL(strUrl);
            testConn = (HttpURLConnection)url.openConnection();
            testConn.connect();
            if(testConn.getResponseCode() > 400)
            {
                System.out.println(strUrl + " - " + testConn.getResponseMessage() + " is broken link.");
            }

            else{
                System.out.println(testConn.getResponseCode());
                System.out.println(testConn.getResponseMessage());
            }


        } catch (Exception e){
            System.out.println(e);
        }
        }


        public String GetCellData(String filePath, String SheetName, int rowNum, int colNum){
try{
            FileInputStream fis= new FileInputStream(new File(filePath));
    Workbook wkbk = WorkbookFactory.create(fis);
    Sheet sheet= wkbk.getSheet(SheetName);
    Row row= sheet.getRow(rowNum);
    Cell cell= row.getCell(colNum);

   cellData = cell.toString();
    wkbk.close();

        }

    catch (Exception e){

        System.out.println(e);

    }

            return cellData ;
        }



    }
