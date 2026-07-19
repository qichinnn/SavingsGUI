import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class image extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        // Background Image
        Image image = new Image("file:/C:/Users/Chin Qi/aaaaaaa/src/background.png");
        ImageView bg = new ImageView(image);
        bg.setFitWidth(600);
        bg.setFitHeight(400);

        // House Body
        Rectangle house = new Rectangle(180, 180, 200, 150);
        house.setFill(Color.BEIGE);
        house.setStroke(Color.BLACK);

        // Roof
        Polygon roof = new Polygon();
        roof.getPoints().addAll(
                160.0, 180.0,
                280.0, 80.0,
                400.0, 180.0
        );
        roof.setFill(Color.BROWN);

        // Door
        Rectangle door = new Rectangle(255, 240, 50, 90);
        door.setFill(Color.SADDLEBROWN);

        // Window 1
        Rectangle window1 = new Rectangle(200, 210, 40, 40);
        window1.setFill(Color.LIGHTBLUE);
        window1.setStroke(Color.BLACK);

        // Window 2
        Rectangle window2 = new Rectangle(320, 210, 40, 40);
        window2.setFill(Color.LIGHTBLUE);
        window2.setStroke(Color.BLACK);

        root.getChildren().addAll(
                bg,
                house,
                roof,
                door,
                window1,
                window2
        );

        Scene scene = new Scene(root, 600, 400);

        stage.setTitle("House");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}