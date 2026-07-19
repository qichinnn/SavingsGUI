import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;


public class LoginForm extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Label title = new Label("Name:");
        title.setLayoutX(50);
        title.setLayoutY(50);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TextField nameField = new TextField();
        nameField.setLayoutX(150);
        nameField.setLayoutY(50);

        Label passwordLabel = new Label("Password:");
        passwordLabel.setLayoutX(50);
        passwordLabel.setLayoutY(100);

        PasswordField passwordField = new PasswordField();
        passwordField.setLayoutX(150);
        passwordField.setLayoutY(100);

        Button loginButton = new Button("Login");
        loginButton.setLayoutX(150);
        loginButton.setLayoutY(160);

        loginButton.setOnAction(e -> {
            System.out.println("Status: Waiting for login...");
        });

        root.getChildren().addAll(
                title,
                nameField,
                passwordLabel,
                passwordField,
                loginButton);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Login Form");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}