import java.awt.*;
import java.awt.image.*;
import java.io.*;
import javax.swing.*;
import org.apache.logging.log4j.*;
import org.apache.poi.ss.usermodel.*;
import jp.co.extreme.base.log.log4j.*;
import jp.co.extreme.doc.*;
import jp.co.extreme.doc.renderer.*;
import jp.co.extreme.doc.util.*;
import jp.co.extreme.poi.excel.*;


/**
 * Convert Workbook to Image.
 */
public class WorkbookToImage {

  public static void main(String[] args) throws Exception {
    Logger l4jLogger = LogManager.getLogger(PrintImage.class.getSimpleName());
    BsLoggerLog4j logger = new BsLoggerLog4j(l4jLogger);

    InputStream is = WorkbookToImage.class.getResourceAsStream("workbool_1.xlsx");
    Workbook workbook = PiexWorkbookUtil.getInstance().createWorkbook(is);

    PiexWorkbookToBook workbookToBook = PiexWorkbookToBook.createConverter(workbook);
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
      ImagePanel imagePanel = new ImagePanel(bufferedImage);
      basePanel.add(imagePanel);
      width = Math.max(width, bufferedImage.getWidth());
      height = Math.max(height, bufferedImage.getHeight());
    }

    JFrame frame = new JFrame();
    frame.add(basePanel);
    frame.setSize(width, height);
    frame.setVisible(true);
  }

}
