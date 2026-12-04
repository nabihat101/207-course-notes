/**
 * Class for rectangle object
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Initializes the fields
     * @param w - width of rect.
     * @param h - height of rect.
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    /**
     * Calculates area of rectangle
     * @return area of rectangle
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor - scaling
     */
    public void scale(double factor) {
        width = width * factor;
        height = height * factor;
    }

    /**
     * Returns if larger than other rectangle
     * @param other rectangle
     * @return true or false
     */
    public boolean isLargerThan(Rectangle other) {
        if (area() > other.area())
            return true;
        else
            return false;
    }
}
