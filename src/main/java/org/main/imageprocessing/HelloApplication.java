package org.main.imageprocessing;

import javafx.application.Application;
import javafx.stage.Stage;
import org.main.imageprocessing.filter.BrightImageFilter;
import org.main.imageprocessing.filter.GrayScaleFilter;
import org.main.imageprocessing.filter.ImageFilter;
import org.main.imageprocessing.image.DrawImagesOnCanvas;
import org.main.imageprocessing.io.FileImageIO;
import org.main.imageprocessing.io.ImageIoInterface;
import org.main.imageprocessing.processor.ImageProcessor;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        ImageIoInterface imageIO = new FileImageIO();
        DrawImagesOnCanvas drawImagesOnCanvas = DrawImagesOnCanvas.getInstance();
        drawImagesOnCanvas.initialise(stage);

//        ImageFilter imageFilter = new BrightImageFilter(100);
//        processor.processImage(image,10,imageFilter,drawImagesOnCanvas);
    }

    public static void main(String[] args) {
        launch();
    }
}