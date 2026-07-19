import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class yonghui extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Label status = new Label("Click anywhere");
        Pane pane = new Pane(status);

        pane.setPrefSize(400, 300);

        pane.setOnMouseClicked(e -> {
            status.setText("Mouse clicked at: (" + e.getX() + ", " + e.getY() + ")");
        });

        
        root.getChildren().addAll(pane);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Musang King");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}