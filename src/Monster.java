import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;

import java.util.List;
import java.util.Random;

public class Monster extends Characters{

    private int cpt=0;
    public Monster(double x, double y) {
        super(x, y, 30, 30, 2);
    }

    public void resolveMove(List<GameObject> gos){

        switch ( (int) getRotation()) {
            case 0 -> this.move(0,-vitesse,this.getRotation(), gos);
            case 90 -> this.move(vitesse,0,this.getRotation(), gos);
            case 180 -> this.move(0,vitesse,this.getRotation(), gos);
            case 270 -> this.move(-vitesse,0,this.getRotation(), gos);
        }
        if(cpt>=150){
            changeDirection();
            cpt=0;
        }
        else
            ++cpt;

    }
    @Override
    void createToken(double x, double y) {

        Rectangle corps = new Rectangle(-this.width/2,-this.height/2,this.width,this.height);
        corps.setFill(Color.DARKGREEN);
        corps.setOpacity(0.5);

        Circle oeil1= new Circle(8-this.width/2,1-this.height/2,3);
        //oeil1.setStroke(Color.WHITE);
        oeil1.setFill(Color.BLACK);
        //oeil1.setStrokeWidth(2);

        Circle oeil2= new Circle(22-this.width/2,1-this.height/2,3);
        //oeil2.setStroke(Color.WHITE);
        oeil2.setFill(Color.BLACK);
        //oeil2.setStrokeWidth(2);

        // Ajout au Group
        this.token = new Group(
                oeil1,
                oeil2,
                corps

        );


        for (int k=0; k<3;++k){
            Ellipse e=new Ellipse(15-width/2,k*10+5-height/2,3,5);
            e.setFill(Color.GREEN);
            token.getChildren().add(e);
        }

        // Position sur la carte
        this.token.setLayoutX(x);
        this.token.setLayoutY(y);
    }

    @Override
    public void onCollideWith(GameObject go) {
        changeDirection();
        if (go instanceof Joueur)
            ((Joueur) go).reciveDamages(2);
    }
    private void changeDirection(){
        Random r =new Random();
        int randomInt = r.nextInt(0,4);
        System.out.println(randomInt);
        this.setRotation(randomInt*90);
    }
}
