import java.util.List;

public interface Movable {
    public void onCollideWith(GameObject go);
    public  void move(double dx, double dy, double rot, List<GameObject> gos);
}
