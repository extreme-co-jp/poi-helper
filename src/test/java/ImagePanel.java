import java.awt.*;
import javax.swing.*;


/**
 * ImagePanel
 */
public class ImagePanel extends JPanel {

  private Image image;

  public ImagePanel(Image image) {
    this.image = image;
    this.setPreferredSize(new Dimension(image.getWidth(null), image.getHeight(null)));
  }

  @Override
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.drawImage(image, 0, 0, this);
  }

}