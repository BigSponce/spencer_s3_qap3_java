package Problem2;
import java.util.Arrays;

public class PointDemo {

    public static void main(String[] args) {
        Point p1 = new Point (1,4);
        Point p2 = new Point ();
        MoveablePoint mp1 = new MoveablePoint(p1.getX(), p1.getY(), 3, 4);

        System.out.println(); // blank line for readability.
        System.out.println(p1.getX());
        System.out.println(p1.getY());

        System.out.println(); // blank line for readability.
        p2.setX(4);
        p2.setY(1);
        System.out.println(Arrays.toString(p2.getXY()));
        p2.setXY(2, 2);
        System.out.println(p2.toString());

        System.out.println(); // blank line for readability.
        System.out.println(mp1.getxSpeed());
        System.out.println(mp1.getySpeed());
        mp1.setxSpeed(2);
        mp1.setySpeed(2);
        System.out.println(Arrays.toString(mp1.getSpeed()));
        mp1.Move();
        mp1.setSpeed(0, 0);

        System.out.println(mp1.toString());

        System.out.println(); // blank line for readability.




    }
}
