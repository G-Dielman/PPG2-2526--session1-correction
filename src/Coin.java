import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Coin extends Item{

    public Coin(double x, double y) {
        super(x, y, 20, 20,1);
    }

    @Override
    void createToken(double x, double y) {

        // Corps principal : cercle doré
        Circle corps = new Circle(this.width/2, this.height/2, this.width / 2);
        corps.setFill(Color.GOLD);
        corps.setStroke(Color.DARKGOLDENROD);
        corps.setStrokeWidth(3);

        // Relief intérieur
        Circle relief = new Circle(this.width/2, this.height/2, this.width / 2 - 5);
        relief.setFill(Color.GOLDENROD);
        relief.setOpacity(0.6);



        // Group final
        this.token = new Group(
                corps,
                relief
        );

        // Position dans la scène
        this.token.setLayoutX(x);
        this.token.setLayoutY(y);
    }

}
