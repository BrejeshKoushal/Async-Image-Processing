package org.main.imageprocessing.filter;

import lombok.NoArgsConstructor;

import java.awt.*;
import java.awt.image.BufferedImage;
public class GrayScaleFilter implements ImageFilter{

    @Override
    public BufferedImage filter(BufferedImage originalImage) {
        if (originalImage == null) {
            return null;
        }
        int width = originalImage.getWidth();
        int height = originalImage.getHeight();
        BufferedImage grayImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                Color color = new Color(originalImage.getRGB(x, y));
                int red = color.getRed();
                int green = color.getGreen();
                int blue = color.getBlue();
                int grayValue = (int) (0.299 * red + 0.587 * green + 0.114 * blue);
                Color grayColor = new Color(grayValue, grayValue, grayValue);
                grayImage.setRGB(x, y, grayColor.getRGB());
            }
        }
        return grayImage;
    }
}
