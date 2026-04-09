import java.awt.*;
import java.util.*;

public class Snake {

    private LinkedList<Point> body = new LinkedList<>();
    private int dx = 20, dy = 0;

    public Snake() {
        body.add(new Point(100, 100));
    }

    public void move() {
        Point head = new Point(body.getFirst());
        head.translate(dx, dy);
        body.addFirst(head);
        body.removeLast();
    }

    public void grow(int amount) {
        for (int i = 0; i < amount; i++) {
            body.add(new Point(body.getLast()));
        }
    }

    public boolean eat(Food food) {
        if (body.getFirst().equals(food.getPosition())) {
            food.applyEffect(this); // 🔥 activa poderes
            return true;
        }
        return false;
    }

    public void changeDirection(int key) {
        if (key == 37 && dx == 0) { dx = -20; dy = 0; }
        if (key == 39 && dx == 0) { dx = 20; dy = 0; }
        if (key == 38 && dy == 0) { dx = 0; dy = -20; }
        if (key == 40 && dy == 0) { dx = 0; dy = 20; }
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        for (Point p : body) {
            g.fillRect(p.x, p.y, 20, 20);
        }
    }

    // 🔥 POSICIÓN DE LA CABEZA
    public int getHeadX() {
        return body.getFirst().x;
    }

    public int getHeadY() {
        return body.getFirst().y;
    }
}