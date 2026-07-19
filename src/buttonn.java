import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class buttonn extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Button savebutton = new Button("OK!");
        savebutton.setLayoutX(150);
        savebutton.setLayoutY(100);

        Button cancelbutton = new Button("Cancel.");
        cancelbutton.setLayoutX(250);
        cancelbutton.setLayoutY(100);

        savebutton.setOnAction(e -> {
            System.out.println("OK button clicked!");
        });

        cancelbutton.setOnAction(e -> {
            System.out.println("Cancel button clicked!");
        });

        root.getChildren().add(savebutton);
        root.getChildren().add(cancelbutton);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Button");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}