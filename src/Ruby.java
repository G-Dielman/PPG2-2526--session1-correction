import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;

public class Ruby extends Item{
    public Ruby(double x, double y) {
        super(x, y, 25, 25, 3);
    }

    @Override
    void createToken(double x, double y) {

        // Corps principal : diamant en 4 points (forme basique)
        Polygon diamant = new Polygon(
                0, -this.height / 2,      // haut
                this.width / 2, 0,        // droite
                0, this.height / 2,       // bas
                -this.width / 2, 0        // gauche
        );
        diamant.setFill(Color.CYAN);
        diamant.setStroke(Color.DARKBLUE);
        diamant.setStrokeWidth(3);

        // Facettes supérieures
        Polygon facet1 = new Polygon(
                0, -this.height/2,
                this.width/2, 0,
                0, -this.height/4
        );
        facet1.setFill(Color.LIGHTBLUE);

        Polygon facet2 = new Polygon(
                0, -this.height/2,
                0, -this.height/4,
                -this.width/2, 0
        );
        facet2.setFill(Color.AZURE);

        // Facettes inférieures
        Polygon facet3 = new Polygon(
                0, this.height/2,
                this.width/2, 0,
                0, this.height/4
        );
        facet3.setFill(Color.DEEPSKYBLUE);

        Polygon facet4 = new Polygon(
                0, this.height/2,
                0, this.height/4,
                -this.width/2, 0
        );
        facet4.setFill(Color.SKYBLUE);

        // Assemblage
        this.token = new Group(
                diamant,
                facet1,
                facet2,
                facet3,
                facet4
        );

        // Position dans la scène
        this.token.setLayoutX(x);
        this.token.setLayoutY(y);
    }

}
