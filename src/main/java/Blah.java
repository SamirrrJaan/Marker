import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Blah {
    public static void go() throws IOException {
        BufferedImage img = ImageIO.read(new File("workFiles/photoNormal.png"));
        createImage(resizeImage(img, 47, 27));
    }

    public static BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) throws IOException {
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
        graphics2D.dispose();
        return resizedImage;
    }

    public static void createImage(BufferedImage img) throws IOException {
        File f = new File("workFiles/resizedImage.png");
        ImageIO.write(img, "PNG", f);
    }
}
