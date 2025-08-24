package org.main.imageprocessing.io;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class FileImageIO implements ImageIoInterface {

    @Override
    public <T> BufferedImage readImage(T src) {
        try {
            String imagePath = (String) src;
            File imageFile = new File(imagePath);
            return ImageIO.read(imageFile);
        }
        catch (Exception ex){
            System.err.println("Can't read the image");
            return null;
        }
    }

    @Override
    public void sendImage(BufferedImage image) {

    }
}
