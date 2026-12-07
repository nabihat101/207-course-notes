
/**
 * Class for rectangle objects.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Initializes the fields.
     *
     * @param w the width of the rectangle
     * @param h the height of the rectangle
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates the area of the rectangle.
     *
     * @return the area of the rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * Scales the rectangle.
     *
     * @param factor the scaling factor
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns whether this rectangle is larger than another rectangle.
     *
     * @param other the other rectangle
     * @return true if this rectangle is larger, false otherwise
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
