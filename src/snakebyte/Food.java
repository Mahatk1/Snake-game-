package snakebyte;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/******************************************************************
 * This class is a part of your GitHub Snake Game Project
 * FIXME: Update this class to set the location of food and
 *        check collisions with the snake object. The snake object
 *        grows longer with each food collision, i.e., eating the
 *        food.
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
        //TODO : set snake location on screen
    }

    public void checkSnakeCollision() {
        double snakeHeadX = snake.getX() + Snake.SQUARE / 2.0;
        double snakeHeadY = snake.getY() + Snake.SQUARE / 2.0;

        //TODO: check for snake collision with the food.
        //      If there is a collision, then move to a new random location,
        //      increase the score by one and grow the snake by one square.

                //TODO: increment score when snake collides with food.
                //TODO: grow snake by one square when snake collides with food.
    }


    public void draw(Graphics foodGraphics) {
        Graphics2D 	foodDrawer 	= (Graphics2D) foodGraphics;
        Rectangle2D food 	    = new Rectangle2D.Double(x, y, SIZE, SIZE);

        foodDrawer.setColor(foodColor);     //set food color
        foodDrawer.fill(food);              //fill in food color in outlined food shape.
    }


    //TODO: return current score of game.
    public int getScore() {
        return 0;
    }

    public void setLocation() {
        //TODO: set random location for the food on screen.

        //TODO: Reflect if at/on the left wall

        //TODO: Reflect if at/on the bottom wall

    }

}
