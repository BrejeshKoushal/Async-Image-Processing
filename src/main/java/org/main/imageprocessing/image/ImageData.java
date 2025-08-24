package org.main.imageprocessing.image;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.awt.image.BufferedImage;

@Getter
@Setter
@AllArgsConstructor
public class ImageData {
    private BufferedImage image;
    private int i;
    private int j;
    private int x;
    private int y;

}
