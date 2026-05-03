package DDTByexcelFile;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DDTByexcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("D:\\SoftwareTesting\\4.Selenium\\Class Notes\\ReadingDatafromExcel.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("DDT");
//		Row row = sh.getRow(0);
//		Cell c1 = row.getCell(0);
//		String data1 = c1.getStringCellValue();
//		Cell c2 = row.getCell(1);
//		String data2 = c2.getStringCellValue();
//		Cell c3 = row.getCell(2);
//		double data3 = c3.getNumericCellValue();
//		System.out.println(data1);
//		System.out.println(data2);
//		System.out.println(data3);
		String data1 = wb.getSheet("DDT").getRow(0).getCell(0).getStringCellValue();
		String data2 = wb.getSheet("DDT").getRow(0).getCell(1).getStringCellValue();
		double data3 = wb.getSheet("DDT").getRow(0).getCell(2).getNumericCellValue();
		String data4 = wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		System.out.println(data4);
		
		
		
	}
	
	

}
