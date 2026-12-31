package gr.aueb.cf.ch14;

public class Point2D extends Point {
    private double y;

    public Point2D() {
        super();
        y = 0.0;
        // Αυτά τα δίνει αυτόματα ως default δεν χρειάζεται να αρχικοποιώ, αρκεί μονό η γραμμή 6
    }

    public Point2D(double x, double y) {
        super(x);
        this.y = y;
    }

    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }

    @Override
    public void movePlusOne() {
        super.movePlusOne();
    }

    @Override
    public String toString() {
        return String.format("(%.2f %.2f)", getX(), getY());
    }
}
