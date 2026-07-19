import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class BasicJavaFX extends Application {

    @Override
    public void start(Stage stage) {

        Button button = new Button("Click me");

        StackPane firstPage = new StackPane();
        firstPage.getChildren().add(button);

        Scene scene = new Scene(firstPage, 400, 300);

        stage.setTitle("JavaFX Example");
        stage.setScene(scene);
        stage.show();

        button.setOnAction(e -> {

            Label title = new Label("JavaFX Layout Example");

            Label nameLabel = new Label("Name:");
            Label valueLabel = new Label("AAA");
            Button sampleButton = new Button("Submit");

            
            HBox topRow = new HBox(10);
            topRow.getChildren().addAll(nameLabel, valueLabel, sampleButton);

            
            VBox infoBox = new VBox(8);
            infoBox.setPadding(new Insets(10));
            infoBox.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-border-color: lightgray;" +
                    "-fx-border-radius: 5;" +
                    "-fx-background-radius: 5;"
            );

            Label info1 = new Label("This is inside a VBox");
            Label info2 = new Label("You can stack items vertically");
            Label info3 = new Label("HBox is used for horizontal layout");

            infoBox.getChildren().addAll(info1, info2, info3);

            
            VBox mainLayout = new VBox(15);
            mainLayout.setPadding(new Insets(20));
            mainLayout.getChildren().addAll(title, topRow, infoBox);

            scene.setRoot(mainLayout);

        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}