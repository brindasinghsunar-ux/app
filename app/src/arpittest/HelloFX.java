package arpittest;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloFX extends Application {

    @Override
    public void start(Stage stage) {
        // 1. Create a Label (The text)
        Label label = new Label("Hello, JavaFX World!");
        label.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2980b9;");

        // 2. Create a Pane (The layout container)
        StackPane root = new StackPane();
        root.getChildren().add(label);

        // 3. Create the Scene (The content inside the window)
        Scene scene = new Scene(root, 400, 200);

        // 4. Set the Stage (The actual window)
        stage.setTitle("My First JavaFX App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}