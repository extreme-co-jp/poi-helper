import java.io.*;
import org.apache.logging.log4j.*;
import org.apache.poi.ss.usermodel.*;
import jp.co.extreme.base.log.*;
import jp.co.extreme.doc.*;
import jp.co.extreme.doc.renderer.*;
import jp.co.extreme.doc.util.*;
import jp.co.extreme.poi.*;
import java.awt.*;
import java.awt.image.*;
import javax.swing.*;


/**
 * Convert Workbook to Image.
 */
public class WorkbookToImage {

  public static void main(String[] args) {
    Logger l4jLogger = LogManager.getLogger(PrintImage.class.getSimpleName());
    BsLoggerLog4j logger = new BsLoggerLog4j(l4jLogger);
    try {

      InputStream is = WorkbookToImage.class.getResourceAsStream("workbool_1.xlsx");
      Workbook workbook = PoiWorkbookUtil.getInstance().createWorkbook(is);

      PoiWorkbookToBook workbookToBook = PoiWorkbookToBook.createConverter(workbook);
      workbookToBook.setLogger(logger);
      DcmBook dcmBook = workbookToBook.toBook(workbook);

      double scale = 1;
      double dpiCoefficient = 100.0d;
      int dpi = (int)Math.round(dpiCoefficient * scale);

      DcrPageRenderer pageRenderer = new DcrPageRenderer();

      JPanel basePanel = new JPanel();
      basePanel.setLayout(new FlowLayout(FlowLayout.LEFT));

      int width = 0;
      int height = 0;
      for (int i = 0; i < dcmBook.getPageCount(); i++) {
        DcmPage dcmPage = dcmBook.getPage(i);
        BufferedImage bufferedImage = DcrBookUtil.createImage(dcmPage, BufferedImage.TYPE_INT_ARGB, dpi, pageRenderer);
        // this.getLogger().debug("w="+bufferedImage.getWidth()+" h="+bufferedImage.getHeight());
        ImagePanel imagePanel = new ImagePanel(bufferedImage);
        basePanel.add(imagePanel);
        width = Math.max(width, bufferedImage.getWidth());
        height = Math.max(height, bufferedImage.getHeight());
      }
      JFrame frame = new JFrame();
      frame.add(basePanel);
      frame.setSize(width, height);
      frame.setVisible(true);
    } catch (Exception ex) {
      logger.error(ex);
    }
  }

}
