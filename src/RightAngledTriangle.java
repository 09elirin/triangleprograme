public class RightAngledTriangle extends Triangle {

    public RightAngledTriangle(Point p1, double l1, double l2){
        super(p1, RAPoint2(p1, l1), RAPoint3(p1, l2));
    }

    public static Point RAPoint2(Point p1, double l1) {
        double p2x = p1.getxCoordinate() + l1;
        return new Point(p2x, p1.getyCoordinate());
    }

    public static Point RAPoint3(Point p1, double l2){
        double p3y = p1.getyCoordinate() + l2;
        return new Point(p1.getxCoordinate(), p3y);

    }

    public double[] getAngles(){
        double angle1 = Math.toDegrees(Math.acos(((Math.pow(this.line3.distanceLine(), 2) + Math.pow(this.line1.distanceLine(), 2) - Math.pow(this.line2.distanceLine(), 2)) / (2 * this.line3.distanceLine() * this.line1.distanceLine()))));
        double angle2 = Math.toDegrees(Math.acos(((Math.pow(this.line2.distanceLine(), 2) + Math.pow(this.line1.distanceLine(), 2) - Math.pow(this.line3.distanceLine(), 2)) / (2 * this.line2.distanceLine() * this.line1.distanceLine()))));
        double angle3 = (180 - angle1) - angle2;
        return new double[]{angle1, angle2, angle3};
    }








}
