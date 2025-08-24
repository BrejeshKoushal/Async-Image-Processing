package org.main.imageprocessing.filter;

import java.awt.*;
import java.awt.image.BufferedImage;

public class BrightImageFilter implements ImageFilter{
    private final int brightnessFactor;

    public BrightImageFilter(int brightnessFactor) {
        this.brightnessFactor = brightnessFactor;
    }

    @Override
    public BufferedImage filter(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb = image.getRGB(x, y);
                Color color = new Color(rgb, true);

                int r = clamp(color.getRed() + brightnessFactor);
                int g = clamp(color.getGreen() + brightnessFactor);
                int b = clamp(color.getBlue() + brightnessFactor);

                Color newColor = new Color(r, g, b, color.getAlpha());
                result.setRGB(x, y, newColor.getRGB());
            }
        }
        return result;
    }

    private int clamp(int value) {
        return Math.min(255, Math.max(0, value));
    }
}
