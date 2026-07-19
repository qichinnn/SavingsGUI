import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class profile extends Application {

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();

       
        Rectangle bg = new Rectangle(0, 0, 400, 600);
        bg.setFill(Color.web("#FFA07A"));

        
        Arc arc = new Arc(200, 0, 180, 90, 0, 180);
        arc.setFill(Color.web("#E6E6FA"));

        
        Polygon star = new Polygon();
        star.getPoints().addAll(
                20.0,0.0,
                25.0,15.0,
                40.0,15.0,
                28.0,25.0,
                34.0,40.0,
                20.0,30.0,
                6.0,40.0,
                12.0,25.0,
                0.0,15.0,
                15.0,15.0
        );

        star.setFill(Color.GOLD);
        star.setLayoutX(320);
        star.setLayoutY(60);

     
        Text wow = new Text(40,120,"!!");
        wow.setFill(Color.RED);
        wow.setFont(Font.font("Arial", FontWeight.EXTRA_BOLD, 50));
        wow.setRotate(-20);

        
        Image image = new Image("file:/C:\\Users\\Chin Qi\\aaaaaaa\\src\\Image_20260703112248_369_14.jpg");

        ImageView photo = new ImageView(image);
        photo.setFitWidth(120);
        photo.setFitHeight(120);
        photo.setX(140);
        photo.setY(20);

        
        Circle border = new Circle(200,80,65);
        border.setFill(Color.TRANSPARENT);
        border.setStroke(Color.WHITE);
        border.setStrokeWidth(6);

        
        Text name = new Text(105,185,"Kagura");
        name.setFill(Color.WHITE);
        name.setFont(Font.font("Arial", FontWeight.BOLD,34));

        
        Text title = new Text(115,220,"Yato Family");
        title.setFill(Color.DARKSLATEGRAY);
        title.setFont(Font.font(
                "Arial",
                FontWeight.NORMAL,
                FontPosture.ITALIC,
                22));

        
        Text bio = new Text(
                65,
                280,
                "Loves manga, food,\nand funny adventures."
        );
        bio.setFill(Color.WHITE);
        bio.setFont(Font.font(18));

        Rectangle card = new
    Rectangle(40, 250, 320, 150);
        card.setArcWidth(30);
        card.setArcHeight(30);

        card.setFill(Color.web("#f5f7f9"));

        root.getChildren().add(card);
        
        Text posts = new Text(55,370,"Posts : 13");
        posts.setFont(Font.font("Courier New",20));
        posts.setFill(Color.DARKBLUE);

        
        Text followers = new Text(210,370,"Followers : 1000");
        followers.setFont(Font.font("Courier New",20));
        followers.setFill(Color.DARKBLUE);

        root.getChildren().addAll(
                bg,
                arc,
                star,
                wow,
                photo,
                border,
                name,
                title,
                bio,
                posts,
                followers
        );

        Scene scene = new Scene(root,400,600);

        stage.setTitle("Profile Card");
        stage.setScene(scene);
        stage.show();
    }
    

    public static void main(String[] args) {
        launch(args);
    }
}