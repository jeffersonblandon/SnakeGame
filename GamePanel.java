import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener {

    Timer timer;
    Snake snake;
    Food food;

    public GamePanel() {
        setPreferredSize(new Dimension(600, 600));
        setBackground(Color.BLACK);

        snake = new Snake();
        food = new Food();

        timer = new Timer(120, this);
        timer.start();

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                snake.changeDirection(e.getKeyCode());
            }
        });

        setFocusable(true);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        snake.draw(g);
        food.draw(g);
    }

    public void actionPerformed(ActionEvent e) {
        snake.move();

        if (snake.eat(food)) {
            food.randomPosition();
        }

        repaint();
    }
}