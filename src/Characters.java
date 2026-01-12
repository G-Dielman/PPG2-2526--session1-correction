import java.util.List;

public abstract class Characters extends GameObject implements Movable {


    public int vitesse;
    public Characters(double x, double y, double width, double height, int vitesse){
        super(x,y,width, height);
        this.vitesse=vitesse;
    }

    public void move(double dx, double dy, double rot, List<GameObject> gos){
        this.setRotation( rot );

        double oldX= this.getX();
        double oldY= this.getY();

        this.setX( oldX + dx );
        this.setY( oldY + dy );


        for (var g : gos) {
            if( g != this && this.collideWith(g)){
                this.setX(oldX);
                this.setY(oldY);
                this.onCollideWith(g);
            }
        }

    }


    public boolean collideWith(GameObject go){
        return collideBottom(go) || collideLeft(go) || collideRight(go) || collideTop(go);
    }


    public boolean collideLeft(GameObject elem){

        double xGauchePerso = getXLeft();

        boolean result = this.getY() >= elem.getYTop()
                            &&  this.getY() <= elem.getYBottom()
                            &&  xGauchePerso <= elem.getXRight()
                            &&  xGauchePerso >= elem.getXLeft();

        return elem.isEnable() && result;

    }
    public boolean collideRight(GameObject elem){

        boolean result =    this.getY() >= elem.getYTop()
                            &&  this.getY() <= elem.getYBottom()
                            && getXRight() >= elem.getXLeft()
                            && getXRight() <= elem.getXRight();

        return elem.isEnable() && result;
    }

    public boolean collideTop(GameObject elem){


        boolean result =    getX() >= elem.getXLeft()                        //Le centre du token est a droite du coté gauche du elem
                            && getX() <= elem.getXRight()   //Le centre du token est a gauche du coté droit du elem
                            && getYTop() <= elem.getYBottom()                             //Le haut du perso touche le bas d'un elem
                            && getYTop() >= elem.getYTop();                            //Le haut du perso est sous la partie supérieure du elem


        return elem.isEnable() && result;

    }
    public boolean collideBottom(GameObject elem){


        boolean result =    getX() >= elem.getXLeft()                        //Le centre du token est a droite du coté gauche du elem
                            && getX() <= elem.getXRight()
                            && getYBottom() >= elem.getYTop()                            //Le haut du perso touche le bas d'un elem
                            && getYBottom() <= elem.getYBottom();                         //Le haut du perso est sous la partie supérieure du elem

        return elem.isEnable() && result;

    }
}
