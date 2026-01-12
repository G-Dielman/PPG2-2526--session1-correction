import javafx.scene.Group;
import javafx.scene.layout.Pane;

public abstract class GameObject {

    protected Group token;
    protected double width, height;
    private boolean enable = true;

    public GameObject(double x, double y, double width, double height){
        this.width=width;
        this.height=height;
        createToken(x,y);

    }
    protected double getX(){
        return this.token.getLayoutX();
    }
    protected double getY(){
        return this.token.getLayoutY();
    }

    protected void setX(double x){
        this.token.setLayoutX(x);
    }
    protected void setY(double y){
        this.token.setLayoutY(y);
    }

    public boolean isEnable(){
        return this.enable;
    }
    public void disable(){
        this.enable = false;
        token.setVisible(false);
    }



    protected double getXLeft(){
        double xGauchePerso;

        if (token.getRotate() == 0 || token.getRotate() == 180)
            xGauchePerso = token.getLayoutX() - this.width/2;
        else
            xGauchePerso = token.getLayoutX() - this.height/2;

        return xGauchePerso;
    }

    protected double getXRight(){
        double xdroitePerso;

        if (token.getRotate() == 0 || token.getRotate() == 180)
            xdroitePerso = token.getLayoutX() + this.width/2;
        else
            xdroitePerso = token.getLayoutX() + this.height/2;
        return xdroitePerso;

    }

    protected double getYTop(){
        double yHautPerso;

        if (token.getRotate() == 0 || token.getRotate() == 180)
            yHautPerso = token.getLayoutY() - this.height/2;
        else
            yHautPerso = token.getLayoutY() - this.width/2;

        return yHautPerso;
    }

    protected double getYBottom(){
        double yBasPerso;

        if (token.getRotate() == 0 || token.getRotate() == 180)
            yBasPerso = token.getLayoutY() + this.height/2;
        else
            yBasPerso = token.getLayoutY() + this.width/2;

        return yBasPerso;
    }

    protected double getRotation(){return this.token.getRotate();}
    protected void setRotation(double r){
        this.token.setRotate(r);
    }

    protected double getHeight() {
        return height;
    }
    protected double getWidth() {
        return width;
    }

    abstract void createToken(double x, double y);
    protected void addToPane(Pane p){
        p.getChildren().add(this.token);
    }
}
