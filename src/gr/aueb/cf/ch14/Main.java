package gr.aueb.cf.ch14;

public class Main {

    public static void main(String[] args) {
        Point p1 = new Point(15.5);
        Point2D p2 = new Point2D(1.0, 2.0);
        Point3D p3 = new Point3D(10.1, 7.4, 3.0);

        p1.movePlusOne();
        p2.movePlusOne();
        p3.movePlusOne();

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }

    public static void doMovePlusOne(Point point) {
        point.movePlusOne();
    }
}
