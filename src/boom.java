import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class boom extends Application {

    // Status Label
    Label status = new Label("Waiting for action");

    // Named Event Handler
    class OKHandlerClass implements EventHandler<ActionEvent> {

        @Override
        public void handle(ActionEvent event) {
            status.setText("OK button clicked");
        }
    }

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        // Label
        status.setLayoutX(120);
        status.setLayoutY(40);

        // OK Button
        Button button1 = new Button("OK");
        button1.setLayoutX(120);
        button1.setLayoutY(100);

        // Cancel Button
        Button button2 = new Button("Cancel");
        button2.setLayoutX(220);
        button2.setLayoutY(100);

        // Named Event Handler
        OKHandlerClass okHandler = new OKHandlerClass();
        button1.setOnAction(okHandler);

        // Lambda Expression
        button2.setOnAction(e -> {
            status.setText("Operation cancelled");
        });

        root.getChildren().addAll(status, button1, button2);

        Scene scene = new Scene(root, 400, 200);

        stage.setTitle("Exercise 2");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}