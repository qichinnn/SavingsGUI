import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class counter extends Application {

    private int count = 0; 
    Label valueLabel = new Label("Current value: 0");


    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Label status = new Label("Waiting for action");
        status.setLayoutX(185);
        status.setLayoutY(50);

        Button button1 = new Button("OK!");
        button1.setLayoutX(150);
        button1.setLayoutY(100);

        Button button2 = new Button("Reset.");
        button2.setLayoutX(250);
        button2.setLayoutY(100);

        Button button3 = new Button("Cancel.");
        button3.setLayoutX(200);
        button3.setLayoutY(150);

        button1.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                status.setText("OK button clicked!");
            }
        });

        button2.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                status.setText("Waiting for action...");
            }
        });

        button3.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                status.setText("Operation cancelled.");
            }
        });

        root.getChildren().addAll(status, button1, button2, button3);
        Scene scene = new Scene(root, 400, 200);
        stage.setTitle("Button Event Handler");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }

}
