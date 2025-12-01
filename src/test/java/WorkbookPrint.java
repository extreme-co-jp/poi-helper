import java.awt.print.*;
import java.io.*;
import javax.print.attribute.*;
import org.apache.logging.log4j.*;
import org.apache.poi.ss.usermodel.*;
import jp.co.extreme.base.log.*;
import jp.co.extreme.doc.*;
import jp.co.extreme.doc.util.*;
import jp.co.extreme.poi.*;
import jp.co.extreme.print.*;


/**
 * Print Workbook.
 */
public class WorkbookPrint {

  public static void main(String[] args) {
    Logger l4jLogger = LogManager.getLogger(PrintImage.class.getSimpleName());
    BsLoggerLog4j logger = new BsLoggerLog4j(l4jLogger);

    try {
      InputStream is = WorkbookPrint.class.getResourceAsStream("workbool_1.xlsx"); // 2007
      Workbook workbook = PoiWorkbookUtil.getInstance().createWorkbook(is);

      PoiWorkbookToBook workbookToBook = PoiWorkbookToBook.createConverter(workbook);
      workbookToBook.setLogger(logger);
      DcmBook book = workbookToBook.toBook(workbook);

      PrintRequestAttributeSet printRequestAttributeSet = DcpPrintUtil.createPrintRequestAttributeSet(book.getPage(0));
      PrinterJob printerJob = PrinterJob.getPrinterJob();
      if (printerJob.printDialog(printRequestAttributeSet)) {
        DcrPageable pageable = new DcrPageable(book);
        printerJob.setPageable(pageable);
        printerJob.print();
      }

    } catch (Exception ex) {
      logger.error(ex);
    }
  }

}
