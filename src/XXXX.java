import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class XXXX extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Rectangle rectangle = new Rectangle(50, 50, 300, 300);
        rectangle.setFill(Color.WHITE);
        rectangle.setStroke(Color.RED);

        Line line1 = new Line(50, 50, 350, 350);
        line1.setStroke(Color.BLACK);
        Line line2 = new Line(50, 350, 350, 50);
        line2.setStroke(Color.BLACK);

        root.getChildren().addAll(rectangle, line1, line2);

        Scene scene = new Scene(root, 400, 400);

        stage.setTitle("Title: Rectangle and Lines");
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
