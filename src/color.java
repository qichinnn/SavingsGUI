import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;


public class color extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Circle RedCircle = new Circle(70, 70, 30);
        RedCircle.setFill(Color.RED);

        Circle YellowCircle = new Circle(70, 150, 30);
        YellowCircle.setFill(Color.YELLOW);

        Circle GreenCircle = new Circle(70, 230, 30);
        GreenCircle.setFill(Color.GREEN);

        root.getChildren().addAll(RedCircle, YellowCircle, GreenCircle);

        Scene scene = new Scene(root, 200, 300);
        stage.setTitle("Traffic Light");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }

}