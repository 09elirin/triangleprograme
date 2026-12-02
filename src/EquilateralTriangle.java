public class EquilateralTriangle extends Triangle{

    public EquilateralTriangle(Point p1, double l){
        super(p1, ETPoint2(p1, l), ETPoint3(p1, l));
    }

    public static Point ETPoint2(Point p1, double l){
        double p2x = p1.getxCoordinate() + l;
        double p2y = p1.getyCoordinate();
        return new Point(p2x, p2y);


    }

    public static Point ETPoint3(Point p1, double l){
        double p3x = p1.getxCoordinate() + (l * Math.cos(Math.toRadians(60)));
        double p3y = p1.getyCoordinate() + (l * Math.cos(Math.toRadians(30)));
        return new Point(p3x, p3y);
    }

}
