package org.main.imageprocessing.processor;

import org.main.imageprocessing.filter.ImageFilter;
import org.main.imageprocessing.image.DrawImagesOnCanvas;
import org.main.imageprocessing.image.ImageData;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ImageProcessor {
    private final ExecutorService executorService;

    public ImageProcessor() {
        executorService = Executors.newFixedThreadPool(10);
    }

    public void processImage(BufferedImage image, int num, ImageFilter imageFilter, DrawImagesOnCanvas drawFunction) {
        int width = image.getWidth();
        int height = image.getHeight();
        int numOfHorizontalImages = width / num;
        int numOfVerticalImages = height / num;

        List<Future<ImageData>> futures = new ArrayList<>();

        for (int i = 0; i < numOfHorizontalImages; i++) {
            for (int j = 0; j < numOfVerticalImages; j++) {
                BufferedImage subImage = image.getSubimage(i * num, j * num, num, num);
                int finalI = i;
                int finalJ = j;
                Future<ImageData> future = executorService.submit(() -> {
                    BufferedImage result = imageFilter.filter(subImage);
                    return new ImageData(result, finalI * num, finalJ * num, num, num);
                });
                futures.add(future);
            }
        }

        // Process everything first, then render once
        new Thread(() -> {
            try {
                BufferedImage finalImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
                Graphics2D g2d = finalImage.createGraphics();

                for (Future<ImageData> future : futures) {
                    ImageData imgData = future.get();
                    g2d.drawImage(imgData.getImage(), imgData.getI(), imgData.getJ(),
                            imgData.getX(), imgData.getY(), null);
                }
                g2d.dispose();
                drawFunction.addImgToQueue(new ImageData(finalImage, 0, 0, width, height));
            } catch (Exception ex) {
                System.err.println("Error while assembling final image: " + ex.getMessage());
            }
        }).start();
    }
    public BufferedImage processImageAndReturn(BufferedImage image, ImageFilter filter) {
        return filter.filter(image);
    }
}
