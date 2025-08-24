package org.main.imageprocessing.io;

import java.awt.image.BufferedImage;

public interface ImageIoInterface {
    <T>BufferedImage readImage(T src);
    void sendImage(BufferedImage image);
}
