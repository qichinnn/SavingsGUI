import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class abunene extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Pane canvas = new Pane();
        canvas.setPrefSize(400, 300);

        
        canvas.setOnMouseClicked(e -> {
            Circle dot = new Circle(e.getX(), e.getY(), 15);
            dot.setFill(Color.BLUE);
            canvas.getChildren().add(dot);
        });

        root.getChildren().add(canvas);

        Scene scene = new Scene(root, 400, 300);

        stage.setTitle("Mouse Draw");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}