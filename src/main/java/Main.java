import org.apache.poi.xwpf.*;

import org.apache.poi.xwpf.usermodel.*;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        //27*47
//        FileInputStream fis = new FileInputStream("workFiles/idea2.docx");
//        XWPFDocument document = new XWPFDocument(fis);
//        XWPFParagraph paragraph = document.getParagraphs().get(0);
        XWPFDocument document = new XWPFDocument();
        XWPFParagraph paragraph = document.createParagraph();

//        run.setText("Пример текста");

//        run = paragraph.createRun();
//        run.setColor("00FF00");
//        run.setText("Пример текста");
//
//
        BufferedImage img = ImageIO.read(new File("workFiles/photo1.png"));
        BufferedImage imgResized = Blah.resizeImage(img, 47, 27);
        int height = imgResized.getHeight();
        int width = imgResized.getWidth();
        XWPFRun run = paragraph.createRun();
        Blah.createImage(imgResized);
        for(int i = 0; i < height; i ++) {
            for(int j = 0; j < width; j ++ ) {
                System.out.println(Integer.toHexString(imgResized.getRGB(j, i)).substring(2));
                run.setColor(Integer.toHexString(imgResized.getRGB(j, i)).substring(2));
                run.setText("@");
                run = paragraph.createRun();
            }
        }

        FileOutputStream file = new FileOutputStream("workFiles/idea2.docx");
        document.write(file);
        file.close();

    }

    BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) throws IOException {
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_RGB);
        Graphics2D graphics2D = resizedImage.createGraphics();
        graphics2D.drawImage(originalImage, 0, 0, targetWidth, targetHeight, null);
        graphics2D.dispose();
        return resizedImage;
    }

    public void createImage(BufferedImage img) throws IOException {
        File f = new File("workFiles/resizedImage.png");
        ImageIO.write(img, "PNG", f);
    }

}
