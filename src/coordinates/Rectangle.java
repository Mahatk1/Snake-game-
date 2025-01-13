package coordinates;

import java.util.Comparator;
import java.util.Objects;

/******************************************************************
 * These comments represent an example of JavaDoc Comments
 * in the way your instructor likes to write them.
 * DESCRIPTION
 * This class describes a point representing a location (x, y) in
 * coordinate space, specified to double floating point precision.
 ******************************************************************/

public class Rectangle implements Comparable<Rectangle> {
    double height;
    double width;

    public Rectangle(int width, int height) {
        this.height = height;
        this.width  = width;
    }

    public double area() {
        return width * height;
    }

    //TODO: Use this method to Compare Areas
    public static int compareAreas(Rectangle r1, Rectangle r2) {
        return Comparator.comparing(Rectangle::area)
                         .thenComparing(Rectangle::width)
                         .thenComparing(Rectangle::height)
                         .thenComparing(Rectangle::perimeter)
                         .compare(r1, r2);
    }


    //TODO: Use this method to Compare Perimeters
    public static int comparePerimeters(Rectangle r1, Rectangle r2) {
        return Comparator.comparing(Rectangle::perimeter)
                         .thenComparing(Rectangle::width)
                         .thenComparing(Rectangle::height)
                         .thenComparing(Rectangle::area)
                         .compare(r1, r2);
    }


    public int compareTo(Rectangle that) {
        return Comparator.comparing(Rectangle::width)
                         .thenComparing(Rectangle::height)
                         .thenComparing(Rectangle::area)
                         .thenComparing(Rectangle::perimeter)
                         .compare(this, that);
    }


    @Override
    public boolean equals(Object obj) {
        if(obj instanceof Rectangle that){
            return Objects.equals(this.width , that.width)   &&
                   Objects.equals(this.height, that.height);
        }
        return false;
    }

    public double height() {
        return height;
    }

    public double perimeter() {
        return 2 * width + 2 * height;
    }

    public double width() {
        return width;
    }

    @Override
    public String toString() {
        return String.format("[%.0f, %.0f]", width, height);
    }

}
