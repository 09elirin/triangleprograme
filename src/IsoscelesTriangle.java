public class IsoscelesTriangle extends Triangle {

    public IsoscelesTriangle(Point p1, double l, double h){
        super(p1, ITPoint2(p1, l), ITPoint3(p1, h, l));

    }

    public static Point ITPoint2(Point p1, double l){
        double p2x = p1.getxCoordinate() + l;
        return new Point(p2x,p1.getyCoordinate());

    }

    public static Point ITPoint3(Point p1, double h, double l){
        double p3x = p1.getxCoordinate() + (0.5 * l);
        double p3y = p1.getyCoordinate() + h;
        return new Point(p3x, p3y);

    }

    private double getAngles(){
        return Math.toDegrees(Math.acos(((Math.pow(this.line3.distanceLine(), 2) + Math.pow(this.line1.distanceLine(), 2) - Math.pow(this.line2.distanceLine(), 2)) / (2 * this.line3.distanceLine() * this.line1.distanceLine()))));

    }


    @Override
    public String toString(){
        return ("(" + this.p1.getxCoordinate() + ", " + this.p1.getyCoordinate() + ") " + "(" + this.p2.getxCoordinate() + ", " + this.p2.getyCoordinate() + ") " + "(" + this.p3.getxCoordinate() + ", " + this.p3.getyCoordinate() + ") " + "with base angle: " + getAngles() + " degrees");
    }





}
