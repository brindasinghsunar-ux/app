package arpittest;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Register {

    // Link to the same service used in Login
    LoginService service = new LoginServiceImpl();

    public void show(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(40));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f4f7f6;");

        Label title = new Label("📝 Create Account");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        // Input Fields
        TextField txtUser = new TextField();
        txtUser.setPromptText("Username");
        
        TextField txtEmail = new TextField();
        txtEmail.setPromptText("Email Address");
        
        PasswordField txtPass = new PasswordField();
        txtPass.setPromptText("Password");

        Button btnRegister = new Button("Register");
        btnRegister.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
        btnRegister.setPrefWidth(150);

        Hyperlink linkLogin = new Hyperlink("Already have an account? Login here");
        Label lblMsg = new Label();

        // Register Button Logic
        btnRegister.setOnAction(e -> {
            User newUser = new User();
            newUser.username = txtUser.getText();
            newUser.email = txtEmail.getText();
            newUser.password = txtPass.getText();
            newUser.role = "user";

            if (service.register(newUser)) {
                lblMsg.setText("✅ Success! You can login now.");
                lblMsg.setStyle("-fx-text-fill: green;");
            } else {
                lblMsg.setText("❌ Username already exists!");
                lblMsg.setStyle("-fx-text-fill: red;");
            }
        });

        // Back to Login Logic
        linkLogin.setOnAction(e -> {
            Main loginPage = new Main();
            loginPage.start(stage);
        });

        root.getChildren().addAll(title, txtUser, txtEmail, txtPass, btnRegister, lblMsg, linkLogin);

        Scene scene = new Scene(root, 400, 450);
        stage.setTitle("Register - Lost & Found");
        stage.setScene(scene);
    }
}