package snakebyte;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.ArrayList;

/******************************************************************
 * This class is used in your GitHub Snake Game Project.
 * FIXME: Update this class to create a snake object.
 * CLASS DESCRIPTION
 * This class uses an ArrayList to draw the snake body graphics
 * on the game panel.
 ******************************************************************/
public class Snake {

    public static final int  SQUARE     = 8;
    public static final int  START_SIZE = 10;
    public static final int  START_X_LOCATION = GamePanel.WIDTH  / 2;
    public static final int  START_Y_LOCATION = GamePanel.HEIGHT / 2;

    private final Color         bodyColor;
    public  Direction           direction;
    public  boolean             isMoving;
    private final List<Point>   snakeBody;

    public Snake() {
        bodyColor           = Color.WHITE;
        isMoving            = false;
        snakeBody           = make();
    }

    public void draw(Graphics snakeGraphics) {
        Graphics2D pen = (Graphics2D) snakeGraphics;
        pen.setColor(bodyColor);
        double xLocation, yLocation;

        // draw the snake body at given location
        for (Point point : snakeBody) {
            //FIXME: Uncomment when Point methods implemented
//            xLocation = point.getX();
//            yLocation = point.getY();
//            Rectangle2D body = new Rectangle2D.Double(xLocation, yLocation, SQUARE, SQUARE);
//            pen.draw(body);
        }
    }


    //FIXME: return x location of snake on screen.
    public double getX() {
        return 0;
    }

    //FIXME: return y location of snake on screen.
    public double getY() {
        return 0;
    }

    //FIXME: updates if snake body has to get longer (grow).
    public void grow() {

    }

    //FIXME: checks, if the snake body overlaps with another portion
    //       of its' body, i.e., two body locations are in the same spot
    //       returns true if it does.
    public boolean hasSelfCollision() {
        double x = getX();				// snake head location X
        double y = getY();				// snake head location Y

        return false;
    }


    private ArrayList<Point> make() {

        //FIXME: create an ArrayList of points to make the snake body

        //FIXME: add starting point (front of snake) to the array list

        //FIXME: add each additional point to create the snake body (use loop)

        //FIXME: return the starting snake body
        return null;
    }


    public void move() {

        //FIXME: update the condition for the snake to move.
            //FIXME: update the head and tail location of snake body

            //FIXME: new (x, y) location of head of snakeBody


            //FIXME: update the snake body locations


    }

}
