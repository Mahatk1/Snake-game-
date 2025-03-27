package snakebyte;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.List;
import java.util.ArrayList;

/******************************************************************
 * This class is used in your GitHub Snake Game Project.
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
            xLocation = point.getX();
            yLocation = point.getY();
            Rectangle2D body = new Rectangle2D.Double(xLocation, yLocation, SQUARE, SQUARE);
            pen.draw(body);
        }
    }


    public double getX() {
        return snakeBody.get(0).getX();
    }

    public double getY() {
        return snakeBody.get(0).getY();
    }

    public void grow() {
        Point tail = snakeBody.get(snakeBody.size()-1);
        snakeBody.add(new Point(tail.getX(), tail.getY()));;
    }

    public boolean hasSelfCollision() {
        double headX = getX();
        double headY = getY();

        for (int i = 1; i < snakeBody.size(); i++) {
            double bodyX = snakeBody.get(i).getX();
            double bodyY = snakeBody.get(i).getY();


            if (headX < bodyX + SQUARE && headX + SQUARE > bodyX &&
                    headY < bodyY + SQUARE && headY + SQUARE > bodyY) {
                return true;
            }
        }
        return false;
    }



    private ArrayList<Point> make() {
        ArrayList<Point> body = new ArrayList<>();

        for(int i = 0; i < START_SIZE; i++){
            body.add(new Point(START_X_LOCATION - (i * SQUARE), START_Y_LOCATION));
        }
        return body;
    }


    public void move() {
        if (!isMoving)
            return;

        double newX = getX() + direction.getX() * SQUARE;
        double newY = getY() + direction.getY() * SQUARE;

        //TODO: Instructor Notes
        //      Like the insert at front add(0, new Point(newX, newY))
        //      and remove last remove(snakeBody.size() - 1) to keep updating snake movement
        snakeBody.add(0, new Point(newX, newY));
        snakeBody.remove(snakeBody.size()-1);


    }

}
