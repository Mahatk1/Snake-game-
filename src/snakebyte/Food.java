package snakebyte;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/******************************************************************
 * This class is a part of your GitHub Snake Game Project
 * CLASS DESCRIPTION
 * This class is used to draw the food graphics on the Game Panel.
 * The food location on the playing area is determined
 * through randomization. The food is represented by a square that
 * is 10 pixels x 10 pixels in size. Their color is lime green on
 * the black background.
 ******************************************************************/
public class Food {

    public static final int SIZE  = 10;
    private final double    n;
    private double          x;
    private double          y;
    private final Color     foodColor;
    private int    	        score;
    private final Snake     snake;


    public Food(Snake snake) {
        this.foodColor  = Color.GREEN;
        this.n          = 1.5;
        this.score 	    = 0;

        this.snake      = snake;
        setLocation();
    }

    public void checkSnakeCollision() {
        double snakeHeadX = snake.getX();
        double snakeHeadY = snake.getY();


        if (snakeHeadX < x + SIZE && snakeHeadX + Snake.SQUARE > x &&
                snakeHeadY < y + SIZE && snakeHeadY + Snake.SQUARE > y) {

            setLocation();
            score++;
            snake.grow();
        }
    }



    public void draw(Graphics foodGraphics) {
        Graphics2D foodDrawer = (Graphics2D) foodGraphics;
        Rectangle2D food = new Rectangle2D.Double(x, y, SIZE, SIZE);

        foodDrawer.setColor(foodColor);
        foodDrawer.fill(food);
    }


    //TODO: return current score of game.
    public int getScore() {
        return score;
    }

    public void setLocation() {
        // Ensure the food's position is within valid bounds
        x = Math.floor(Math.random() * ((double) GamePanel.WIDTH / Snake.SQUARE)) * Snake.SQUARE;
        y = Math.floor(Math.random() * ((double) GamePanel.HEIGHT / Snake.SQUARE)) * Snake.SQUARE;

        if (x >= GamePanel.WIDTH - Snake.SQUARE) {
            x = GamePanel.WIDTH - Snake.SQUARE;
        }
        if (y >= GamePanel.HEIGHT - Snake.SQUARE) {
            y = GamePanel.HEIGHT - Snake.SQUARE;
        }

        if (x < 0){
            x = 0;
        }
        if (y < 0){
            y = 0;
        }
    }


    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

}
