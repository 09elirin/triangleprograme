public class TriangleTest {

    public static void main(String[] args){
        Point testP1 = new Point(3, 4);
        Point testP2 = new Point(-3, -4);
        Line line1 = new Line ((new Point(-1, -1)), (new Point(2, 2)));
        Line line2 = new Line ((new Point(0, 0)), (new Point(3, 3)));
        Line line3 = new Line ((new Point(0, 0)), (new Point(5, 0)));
        Triangle RT1 = new RightAngledTriangle()

        System.out.println("Test Point \n====================================\n");
        System.out.println(testP1.distanceToOrigo() == 5);
        System.out.println(testP2.distanceToOrigo() == 5);
        System.out.println("====================================");
        testP1.moveVertical(3);
        testP2.moveVertical(3);
        System.out.println(testP1.getyCoordinate() == 7);
        System.out.println(testP2.getyCoordinate() == -1);
        System.out.println("====================================");
        testP1.moveHorizontal(5);
        testP2.moveHorizontal(5);
        System.out.println(testP1.getxCoordinate() == 8);
        System.out.println(testP2.getxCoordinate() == 2);
        System.out.println("Test Line \n====================================\n");
        System.out.println(line1.distanceLine() == Math.sqrt(18));
        System.out.println("====================================");
        line1.lineTimesScalar(2);
        System.out.println(line1.distanceLine() == Math.sqrt(72));
        System.out.println("====================================");
        System.out.println(line1.checkIfLinesParallel(line2));
        System.out.println(line1.checkIfLinesParallel(line3));
        System.out.println("Test Line \n====================================\n");




    }
}
