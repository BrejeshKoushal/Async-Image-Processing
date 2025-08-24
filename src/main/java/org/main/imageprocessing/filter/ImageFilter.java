package org.main.imageprocessing.filter;

import java.awt.image.BufferedImage;


public interface ImageFilter {
    BufferedImage filter(BufferedImage image);
}
