import java.awt.*;
import java.util.*;

public class Food {

    Point position;
    private String type;

    private String[] types = {"apple", "banana", "grape", "strawberry"};

    public Food() {
        randomPosition();
    }

    public void randomPosition() {
        Random r = new Random();
        position = new Point(r.nextInt(30) * 20, r.nextInt(30) * 20);
        type = types[r.nextInt(types.length)];
    }

    public void applyEffect(Snake snake) {
        switch (type) {
            case "apple":
                snake.grow(1);
                break;
            case "banana":
                snake.grow(2);
                break;
            case "grape":
                // velocidad (lo agregamos luego)
                break;
            case "strawberry":
                // vida extra (lo agregamos luego)
                break;
        }
    }

    public Point getPosition() {
        return position;
    }

    public void draw(Graphics g) {
        switch (type) {
            case "apple": g.setColor(Color.RED); break;
            case "banana": g.setColor(Color.YELLOW); break;
            case "grape": g.setColor(Color.MAGENTA); break;
            case "strawberry": g.setColor(Color.PINK); break;
        }
        g.fillOval(position.x, position.y, 20, 20);
    }

    public void generate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generate'");
    }
}