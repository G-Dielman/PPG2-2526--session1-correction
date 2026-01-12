import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;

public class Joueur extends Characters{

    private int live = 10;
    private int points = 0;
    public Joueur(double x, double y){
        super(x,y,80,20,5);
    }

    private void drop(Item i){
        this.points += i.value;
        i.disable();
    }
    public void reciveDamages(int damages){
        this.live -= damages;
        switch ( (int) getRotation()) {
            case 0 -> this.setY(this.getY()+10);
            case 90 -> this.setX( this.getX()-10 );
            case 180 -> this.setY(this.getY()-10);
            case 270 -> this.setX( this.getX()+10 );
        }

    }

    void createToken(double x, double y) {

        System.out.println("Méthode créateToken du joueur appelée");
        Ellipse corp= new Ellipse(0,0, width/2, height/2);
        Circle tete = new Circle(0,0,15);
        Circle main = new Circle(32,-10,6);
        Rectangle sword = new Rectangle(25,-13 ,15,3);
        sword.setFill(Color.WHITE);
        corp.setFill(Color.DARKOLIVEGREEN);


        this.token = new Group(corp, tete, main, sword);

        this.token.setLayoutX(x);
        this.token.setLayoutY(y);
    }


    @Override
    public void onCollideWith(GameObject go) {
        if (go instanceof Item)
            drop((Item) go);

        else
            repositionAbout(go);
    }

    private void repositionAbout(GameObject go){
        double actualWidth;

        if (this.getRotation() == 0 || this.getRotation() == 180)
            actualWidth = this.getWidth();
        else
            actualWidth= this.getHeight();

        double actualHeight;

        if (this.getRotation() == 0 || this.getRotation() == 180)
            actualHeight = this.getHeight();
        else
            actualHeight= this.getWidth();

        if( this.collideLeft(go) ){
            double newX = go.getXRight() + actualWidth/2 +1;

            this.setX(newX);

        }

        else if( this.collideRight(go) ){
            double newX = go.getXLeft() - actualWidth/2 -1;

            this.setX(newX);
        }

        else if( this.collideTop(go) ){
            double newY = go.getYBottom()+ actualHeight/2 +1 ;

            this.setY(newY);
        }

        else if( this.collideBottom(go) ){
            double newY = go.getYTop() - actualHeight/2 -1;

            this.setY(newY);
        }

    }

    public int getLive() {
        return this.live;
    }

    public int getPoints() {
        return this.points;
    }
}
