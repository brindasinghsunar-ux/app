package arpittest;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Dashboard {

    public void show(Stage stage, String username) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #ecf0f1;");

        // --- SIDEBAR (Left) ---
        VBox sidebar = new VBox(20);
        sidebar.setPadding(new Insets(30, 20, 30, 20));
        sidebar.setStyle("-fx-background-color: #2c3e50;");
        sidebar.setPrefWidth(200);

        Label lblUser = new Label("Welcome,\n" + username);
        lblUser.setStyle("-fx-text-fill: white; -fx-font-size: 16px; -fx-font-weight: bold;");

        Button btnLost = new Button("Report Lost");
        Button btnFound = new Button("Report Found");
        Button btnClaims = new Button("My Claims");
        Button btnLogout = new Button("Logout");

        // Style all buttons
        String btnStyle = "-fx-background-color: transparent; -fx-text-fill: #bdc3c7; -fx-font-size: 14px; -fx-cursor: hand;";
        btnLost.setStyle(btnStyle);
        btnFound.setStyle(btnStyle);
        btnClaims.setStyle(btnStyle);
        btnLogout.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-background-radius: 5;");

        sidebar.getChildren().addAll(lblUser, new Separator(), btnLost, btnFound, btnClaims, new Spacer(), btnLogout);

        // --- MAIN CONTENT (Center) ---
        VBox content = new VBox(20);
        content.setPadding(new Insets(40));
        content.setAlignment(Pos.TOP_LEFT);

        Label lblHeader = new Label("Dashboard Overview");
        lblHeader.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Simple Stat Cards
        HBox stats = new HBox(20);
        stats.getChildren().addAll(
            createStatCard("Lost Items", "12", "#3498db"),
            createStatCard("Found Items", "8", "#2ecc71"),
            createStatCard("Resolved", "5", "#f1c40f")
        );

        content.getChildren().addAll(lblHeader, stats);

        root.setLeft(sidebar);
        root.setCenter(content);

        // Logout Action
        btnLogout.setOnAction(e -> {
            Main loginPage = new Main();
            loginPage.start(stage);
        });

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Dashboard - Lost and Found System");
        stage.setScene(scene);
    }

    private VBox createStatCard(String title, String value, String color) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(20));
        card.setPrefSize(150, 100);
        card.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 5);");
        
        Label lblT = new Label(title);
        Label lblV = new Label(value);
        lblV.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + color + ";");
        
        card.getChildren().addAll(lblT, lblV);
        return card;
    }
}

// Helper class for sidebar spacing
class Spacer extends Region {
    public Spacer() {
        VBox.setVgrow(this, Priority.ALWAYS);
    }

private void showReportForm(String username) {
    Stage reportStage = new Stage();
    VBox form = new VBox(10);
    form.setPadding(new Insets(20));

    Label header = new Label("Report Lost Item");
    header.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

    TextField itemName = new TextField();
    itemName.setPromptText("What did you lose? (e.g. Wallet, Keys)");

    TextField location = new TextField();
    location.setPromptText("Where did you lose it?");

    DatePicker datePicker = new DatePicker(); // Date selector
    datePicker.setPromptText("Select Date");

    TextField timeField = new TextField();
    timeField.setPromptText("Time (e.g. 14:30)");

    TextArea description = new TextArea();
    description.setPromptText("Describe the item (color, brand, etc.)");
    description.setPrefRowCount(3);

    Button btnSubmit = new Button("Submit Report");
    btnSubmit.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;");

    btnSubmit.setOnAction(e -> {
        // Here we would call a method to save this to the database
        System.out.println("Item Reported: " + itemName.getText() + " by " + username);
        reportStage.close();
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Your report has been filed successfully!");
        alert.showAndWait();
    });

    form.getChildren().addAll(header, itemName, location, datePicker, timeField, description, btnSubmit);
    
    Scene scene = new Scene(form, 400, 500);
    reportStage.setTitle("New Lost Report");
    reportStage.setScene(scene);
    reportStage.show();
}
}
