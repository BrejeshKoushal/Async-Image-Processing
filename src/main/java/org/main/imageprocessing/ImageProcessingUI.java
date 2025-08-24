package org.main.imageprocessing;

import javafx.application.Application;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.main.imageprocessing.filter.BrightImageFilter;
import org.main.imageprocessing.filter.GrayScaleFilter;
import org.main.imageprocessing.filter.ImageFilter;
import org.main.imageprocessing.processor.ImageProcessor;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageProcessingUI extends Application {

    private BufferedImage loadedImage;
    private ImageView imageView;
    private final ImageProcessor processor = new ImageProcessor();

    @Override
    public void start(Stage stage) {
        stage.setTitle("Simple Image Processor");

        Button uploadBtn = new Button("Upload Image");
        Button grayscaleBtn = new Button("Apply Grayscale");
        Button brightnessBtn = new Button("Increase Brightness");

        imageView = new ImageView();
        imageView.setFitWidth(500);
        imageView.setPreserveRatio(true);

        uploadBtn.setOnAction(e -> uploadImage(stage));
        grayscaleBtn.setOnAction(e -> applyGrayscale());
        brightnessBtn.setOnAction(e -> applyBrightness(50));

        VBox layout = new VBox(10, uploadBtn, grayscaleBtn, brightnessBtn, imageView);
        layout.setStyle("-fx-padding: 15; -fx-alignment: center;");

        stage.setScene(new Scene(layout, 600, 600));
        stage.show();
    }

    private void uploadImage(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an Image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            try {
                loadedImage = ImageIO.read(file);
                imageView.setImage(SwingFXUtils.toFXImage(loadedImage, null));
            } catch (IOException e) {
                showAlert("Failed to load image: " + e.getMessage());
            }
        }
    }

    private void applyGrayscale() {
        if (loadedImage == null) {
            showAlert("Please upload an image first!");
            return;
        }
        ImageFilter filter = new GrayScaleFilter();
        BufferedImage result = processor.processImageAndReturn(loadedImage, filter);
        loadedImage = result;
        imageView.setImage(SwingFXUtils.toFXImage(result, null));
    }

    private void applyBrightness(int adjustment) {
        if (loadedImage == null) {
            showAlert("Please upload an image first!");
            return;
        }
        ImageFilter filter = new BrightImageFilter(adjustment);
        BufferedImage result = processor.processImageAndReturn(loadedImage, filter);
        loadedImage = result;
        imageView.setImage(SwingFXUtils.toFXImage(result, null));
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
