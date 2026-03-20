package arpittest;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.time.LocalDate;
public class UserDashboard {
	UserRepository repo = new UserRepository();

    public void show(Stage stage, String username) {
        BorderPane root = new BorderPane();

        // --- TOP BAR ---
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setStyle("-fx-background-color: #34495e;");
        Label lblWelcome = new Label("User Portal: Welcome, " + username);
        lblWelcome.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        topBar.getChildren().add(lblWelcome);
        root.setTop(topBar);

        // --- MAIN CONTENT (The Report Form) ---
        VBox formContainer = new VBox(15);
        formContainer.setPadding(new Insets(30));
        formContainer.setAlignment(Pos.TOP_CENTER);
        formContainer.setStyle("-fx-background-color: #f4f7f6;");

        Label formTitle = new Label("📢 Report a Lost Item");
        formTitle.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Form Fields
        TextField txtItem = new TextField();
        txtItem.setPromptText("What did you lose? (e.g., iPhone 13)");
        txtItem.setMaxWidth(400);

        TextField txtLocation = new TextField();
        txtLocation.setPromptText("Where was it lost? (e.g., Library, Cafeteria)");
        txtLocation.setMaxWidth(400);

        DatePicker datePicker = new DatePicker(LocalDate.now()); // Default to today
        datePicker.setMinWidth(400);

        TextField txtTime = new TextField();
        txtTime.setPromptText("What time? (e.g., 10:30 AM)");
        txtTime.setMaxWidth(400);

        TextArea txtDesc = new TextArea();
        txtDesc.setPromptText("Provide details (color, serial number, etc.)");
        txtDesc.setMaxWidth(400);
        txtDesc.setPrefRowCount(3);

        Button btnSubmit = new Button("Submit Report");
        btnSubmit.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 10 30;");

        Label lblMsg = new Label();

        // Submit Logic
        btnSubmit.setOnAction(e -> {
            if(txtItem.getText().isEmpty() || txtLocation.getText().isEmpty()) {
                lblMsg.setText("❌ Please fill in the Item and Location.");
                lblMsg.setStyle("-fx-text-fill: red;");
            } else {
                // Save to Database via UserRepository
                repo.saveLostItem(
                    txtItem.getText(), 
                    txtLocation.getText(), 
                    datePicker.getValue().toString(), 
                    txtTime.getText(), 
                    txtDesc.getText(), 
                    username
                );
                
                lblMsg.setText("✅ Report submitted successfully!");
                lblMsg.setStyle("-fx-text-fill: green;");
                
                // Clear fields
                txtItem.clear(); txtLocation.clear(); txtTime.clear(); txtDesc.clear();
            }
        });

        formContainer.getChildren().addAll(formTitle, txtItem, txtLocation, datePicker, txtTime, txtDesc, btnSubmit, lblMsg);
        root.setCenter(formContainer);

        // --- LOGOUT BUTTON ---
        Button btnLogout = new Button("Logout");
        btnLogout.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white;");
        btnLogout.setOnAction(e -> new Main().start(stage));
        
        VBox bottomArea = new VBox(btnLogout);
        bottomArea.setPadding(new Insets(10));
        bottomArea.setAlignment(Pos.CENTER);
        root.setBottom(bottomArea);

        Scene scene = new Scene(root, 600, 650);
        stage.setTitle("User Dashboard - Lost & Found");
        stage.setScene(scene);
    }
}
