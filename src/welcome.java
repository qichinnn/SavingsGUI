import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class welcome extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

        Text title = new Text( "Welcome to JavaFX");
        title.setX(100);
        title.setY(80);
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        title.setFill(Color.DARKBLUE);

        root.getChildren().add(title);

        Scene scene = new Scene(root, 400, 200);

        stage.setTitle("Font Output");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}