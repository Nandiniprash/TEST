package DDTByexcelFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class MultipleData1 {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("D:\\SoftwareTesting\\4.Selenium\\Class Notes\\ReadingDatafromExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int lastRow = wb.getSheet("iphone").getLastRowNum();
		for (int i=0; i<=lastRow; i++)
		{
			String data = wb.getSheet("iphone").getRow(i).getCell(0).getStringCellValue();
			System.out.println(data);
		}
		

	}

}
