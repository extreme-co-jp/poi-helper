import java.awt.*;
import java.awt.print.*;
import java.io.*;
import javax.imageio.*;
import javax.print.attribute.*;
import javax.print.attribute.standard.*;
import jp.co.extreme.doc.*;
import jp.co.extreme.doc.util.*;
import jp.co.extreme.shape.*;


/**
 * Image printing.
 */
public class PrintImage {

  public static void main(String[] args) throws Exception {
    InputStream is = PrintImage.class.getResourceAsStream("duke_hips.png");
    Image image = ImageIO.read(is);
    is.close();

    SpmImageShape imageShape = new SpmImageShape();
    imageShape.setImage(image);
    imageShape.setWidth(400);
    imageShape.setHeight(400);
    imageShape.setFitToRegion(true);
    SpmShapeGroup shapeGroup = new SpmShapeGroup();
    shapeGroup.addShape(imageShape);

    DcmPage page = new DcmPage();
    page.setPaperSize(MediaSize.ISO.A4, PageFormat.PORTRAIT);
    page.addGroup(shapeGroup);

    DcmBook book = new DcmBook();
    book.addPage(page);

    PrintRequestAttributeSet printRequestAttributeSet = new HashPrintRequestAttributeSet();
    PrinterJob printerJob = PrinterJob.getPrinterJob();
    if (printerJob.printDialog(printRequestAttributeSet)) {
      DcrPageable pageable = new DcrPageable(book);
      printerJob.setPageable(pageable);
      printerJob.print();
    }
  }

}
