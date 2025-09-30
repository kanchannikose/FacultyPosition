
package faculty.GenericUtilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileUtility {
	
	public static FileInputStream fis;
	public static FileOutputStream fos;
	public static XSSFWorkbook wb;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	                               
	                   //All methods are static , we can call it directly
	
	public static int getRowCount(String xlfile, String sheetName) throws IOException
	{
		fis=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		int rows=sheet.getLastRowNum();
		wb.close();
		fis.close();
		
		return rows;
		
	}
	
	public static int getCellCount(String xlfile, String sheetName, int rownum) throws IOException
	{
		fis=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rownum);
		int cols=row.getLastCellNum();
		wb.close();
		fis.close();
		return cols;
		
	}
	
	public static String getCellData(String xlfile, String sheetName, int rownum, int colnum) throws IOException
	{
		fis=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetName);
		row=sheet.getRow(rownum);
		cell=row.getCell(colnum);
		String data;
		try
		{
			DataFormatter formatter= new DataFormatter();
			String cellDt=formatter.formatCellValue(cell);
		    return cellDt;
		}
		catch (Exception e)
		{
			data="";
		}
		wb.close();
		fis.close();
		return data;
		
	}
	
	public static void setCellData(String xlfile, String sheetname, int rownum, int colnum, String data) throws IOException
	{
		fis=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fis);
		sheet=wb.getSheet(sheetname);
		row=sheet.getRow(rownum);
		cell=row.createCell(colnum);
		cell.setCellValue(data);
		fos=new FileOutputStream(xlfile);
		wb.write(fos);
		wb.close();
		fis.close();
		fos.close();
	}
	

}
