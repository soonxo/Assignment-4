/*
 * Class: CMSC203
 * Instructor: Huseyin Aygun
 * Due: 10/27/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Hudson Jones
 */
public class Plot {
    private int x;
    private int y;
    private int width;
    private int depth;

    // Constructors
    public Plot() {
        this(0, 0, 1, 1);
    }

    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    public Plot(Plot otherPlot) {
        if (otherPlot == null) {
            this.x = 0;
            this.y = 0;
            this.width = 1;
            this.depth = 1;
        } else {
            this.x = otherPlot.x;
            this.y = otherPlot.y;
            this.width = otherPlot.width;
            this.depth = otherPlot.depth;
        }
    }

    // Getters and setters
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getDepth() { return depth; }

    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
    public void setWidth(int width) { this.width = width; }
    public void setDepth(int depth) { this.depth = depth; }

    // Helper edges
    private int left() { return x; }
    private int right() { return x + width; }
    private int top() { return y; }
    private int bottom() { return y + depth; }

    // Determines if two plots overlap
    public boolean overlaps(Plot other) {
        if (other == null) return false;
        if (this.right() <= other.left()) return false;
        if (other.right() <= this.left()) return false;
        if (this.bottom() <= other.top()) return false;
        if (other.bottom() <= this.top()) return false;
        return true;
    }

    // Determines if this plot fully contains another
    public boolean encompasses(Plot other) {
        if (other == null) return false;
        return this.left() <= other.left()
            && this.top() <= other.top()
            && this.right() >= other.right()
            && this.bottom() >= other.bottom();
    }

    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
}
