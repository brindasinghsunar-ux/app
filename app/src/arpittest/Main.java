package arpittest;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    // Linking to the Logic Layer (Services)
    LoginService service = new LoginServiceImpl();

    @Override
    public void start(Stage stage) {
        // --- 1. UI Elements ---
        Label title = new Label("🔐 Lost & Found Login");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField username = new TextField();
        username.setPromptText("Enter Username");
        username.setMaxWidth(220);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter Password");
        password.setMaxWidth(220);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold;");
        loginBtn.setPrefWidth(120);

        Label message = new Label();
        Hyperlink regLink = new Hyperlink("Don't have an account? Register here");

        // --- 2. Button & Link Logic ---
        
        // Login Logic
        loginBtn.setOnAction(e -> {
            String userIn = username.getText();
            String passIn = password.getText();

            boolean success = service.login(userIn, passIn);

            if (success) {
                handleRedirection(stage, userIn);
            } else {
                message.setText("❌ Invalid Username or Password");
                message.setStyle("-fx-text-fill: red;");
            }
        });

        // Register Link Logic
        regLink.setOnAction(e -> {
            Register regPage = new Register();
            regPage.show(stage);
        });

        // --- 3. Layout Setup ---
        VBox layout = new VBox(20);
        layout.getChildren().addAll(title, username, password, loginBtn, message, regLink);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-background-color: #f9f9f9; -fx-padding: 40;");

        // --- 4. Scene & Stage ---
        Scene scene = new Scene(layout, 400, 420); 
        stage.setTitle("Lost & Found Management System");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    } // <--- This correctly closes the start method

    // --- NEW METHOD FOR REDIRECTION (Outside of start, but inside the class) ---
    private void handleRedirection(Stage stage, String username) {
        UserRepository repo = new UserRepository();
        User loggedInUser = repo.getUserByUsername(username);

        // Safety check if user somehow wasn't found in DB
        if (loggedInUser == null) {
            // Check for the hardcoded admin case
            if (username.equalsIgnoreCase("admin")) {
                new Dashboard().show(stage, username);
            }
            return; 
        }

        // Redirect based on role
        if (loggedInUser.role != null && loggedInUser.role.equalsIgnoreCase("admin")) {
            System.out.println("Redirecting to Admin Dashboard...");
            new Dashboard().show(stage, username);
        } else {
            System.out.println("Redirecting to User Dashboard...");
            new UserDashboard().show(stage, username);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}