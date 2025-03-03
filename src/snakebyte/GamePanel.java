package snakebyte;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.io.Serial;
import javax.swing.JPanel;

/******************************************************************
 * This class is used in GitHub Snake Game Project.
 * FIXME: Update this class to display snake, food and game over
 *        Graphics.
 * CLASS DESCRIPTION
 * This class is used to display the food and snake graphics.
 * Most of the graphics operations such as draw, isOver,
 * paintComponent and update have been already been implemented.
 ******************************************************************/
public class GamePanel extends JPanel {

    @Serial
    private static final long serialVersionUID = 5L;
    public static final int HEIGHT = 600;
    public static final int WIDTH  = 600;

    private final Color bgColor ;
    private final Color fontColor;
    private final Color scoreColor;

    Food    food;
    boolean isOver;
    Snake   snake;


    public GamePanel(){
        bgColor     = Color.BLACK;
        fontColor   = Color.RED;
        scoreColor  = new Color(0, 150, 250);
        isOver      = false;
        snake       = new Snake();
        food        = new Food(snake);
    }

    public void draw(Graphics panelGraphics){
        repaint();
        panelGraphics.setColor(bgColor);
        panelGraphics.fillRect(0, 0, WIDTH, HEIGHT);
        panelGraphics.setColor(scoreColor);
        panelGraphics.setFont( new Font("Helvetica", Font.BOLD, 20) );
        panelGraphics.drawString("Score : " + food.getScore() , WIDTH / 20, HEIGHT / 20);
        snake.draw(panelGraphics);
        food.draw(panelGraphics);
    }

    private void printGameOver(Graphics panelGraphics){
        repaint();
        panelGraphics.setColor(fontColor);
        panelGraphics.setFont( new Font("Verdana", Font.BOLD, 60) );
        panelGraphics.drawString("Game Over", WIDTH / 4, HEIGHT / 2);
        panelGraphics.drawString("Score : " + food.getScore() ,  WIDTH / 4, 2 * HEIGHT / 3);
    }

    // checks if game has ended and writes game over graphics.
    public void paintComponent(Graphics panelGraphics) {
        super.paintComponent(panelGraphics);
        draw(panelGraphics);
        if(isOver){
            printGameOver(panelGraphics);
        }
    }

    public void update(Graphics panelGraphics) {
        super.update(panelGraphics);
        paintComponent(panelGraphics);
    }

}
