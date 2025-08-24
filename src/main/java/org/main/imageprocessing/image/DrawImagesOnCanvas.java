package org.main.imageprocessing.image;

import javafx.animation.AnimationTimer;
import javafx.application.Platform;
import javafx.embed.swing.SwingFXUtils;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

public class DrawImagesOnCanvas {
    private static DrawImagesOnCanvas instance;
    private final Queue<ImageData> queue = new LinkedBlockingQueue<>();
    private Canvas canvas;
    private GraphicsContext gc;
    private boolean isDrawing;
    private Stage primaryStage;

    public static DrawImagesOnCanvas getInstance() {
        if (instance == null) {
            instance = new DrawImagesOnCanvas();
        }
        return instance;
    }

    public void addImgToQueue(ImageData image) {
        queue.offer(image);
    }

    public void initialise(Stage primaryStage) {
        this.primaryStage = primaryStage;
        this.canvas = new Canvas(1920, 1080);
        this.gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, 1920, 1080);

        new AnimationTimer() {
            @Override
            public void handle(long now) {
                if (!queue.isEmpty() && !isDrawing) {
                    isDrawing = true;
                    drawNextImg();
                }
            }
        }.start();

        Group root = new Group();
        root.getChildren().add(canvas);
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public void drawNextImg() {
        ImageData imageData = queue.poll();
        if (imageData != null) {
            Platform.runLater(() -> {
                gc.drawImage(SwingFXUtils.toFXImage(imageData.getImage(), null),
                        imageData.getI(), imageData.getJ(),
                        imageData.getX(), imageData.getY());
                System.out.println("Drawing using the thread: " + Thread.currentThread().getName());
                System.out.println("Drawing image at i: %d , j: %d"
                        .formatted(imageData.getI(), imageData.getJ()));
                isDrawing = false;
            });
        } else {
            isDrawing = false;
        }
    }
}
