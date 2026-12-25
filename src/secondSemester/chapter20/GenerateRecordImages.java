package secondSemester.chapter20;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class GenerateRecordImages {
    public static void main(String[] args) throws Exception {
        File outDir = new File("src");
        for (int i = 1; i <= 8; i++) {
            BufferedImage img = new BufferedImage(300, 300, BufferedImage.TYPE_INT_RGB);
            Graphics2D g = img.createGraphics();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // White background and black vinyl record
            g.setColor(Color.WHITE);
            g.fillRect(0, 0, 300, 300);
            g.setColor(Color.BLACK);
            g.fillOval(50, 50, 200, 200);

            // Center label and spindle hole
            g.setColor(Color.WHITE);
            g.fillOval(110, 110, 80, 80);
            g.setColor(Color.BLACK);
            g.setStroke(new BasicStroke(2f));
            g.drawOval(145, 145, 10, 10);

            // Rotated "Java" text matching each step
            AffineTransform old = g.getTransform();
            g.translate(150, 150);
            g.rotate(Math.toRadians((i - 1) * 45.0));
            g.setFont(new Font("SansSerif", Font.BOLD, 22));
            FontMetrics fm = g.getFontMetrics();
            String label = "Java";
            g.drawString(label, -fm.stringWidth(label) / 2, -22);
            g.setTransform(old);

            g.dispose();
            ImageIO.write(img, "jpg", new File(outDir, "record" + i + ".jpg"));
        }
        System.out.println("Created record1.jpg through record8.jpg in src/");
    }
}
