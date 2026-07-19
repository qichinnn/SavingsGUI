import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class xinen extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        TextField nameField = new TextField();
        Label greeting = new Label();
        Button greetButton = new Button("Greet");

        nameField.setLayoutX(100);
        nameField.setLayoutY(50);

        greetButton.setLayoutX(100);
        greetButton.setLayoutY(100);

        greeting.setLayoutX(100);
        greeting.setLayoutY(150);

        greetButton.setOnAction(e -> {
            String name = nameField.getText();

            if (!name.isEmpty()) {
                greeting.setText("Hello, " + name + "!");
            } else {
                greeting.setText("Please enter your name.");
            }
        });

        root.getChildren().addAll(nameField, greetButton, greeting);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Button");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}