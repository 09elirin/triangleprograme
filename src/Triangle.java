public abstract class Triangle implements Move{
    protected Point p1;
    protected Point p2;
    protected Point p3;

    protected Line line1;
    protected Line line2;
    protected Line line3;

    public Triangle(Point p1, Point p2, Point p3){
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;

        this.line1 = new Line(this.p1, this.p2);
        this.line2 = new Line(this.p2, this.p3);
        this.line3 = new Line(this.p3, this.p1);
    }

    @Override
    public void moveHorizontal(double addX){
        this.p1.moveHorizontal(addX);
        this.p2.moveHorizontal(addX);
        this.p3.moveHorizontal(addX);
    }

    @Override
    public void moveVertical(double addY) {
        this.p1.moveVertical(addY);
        this.p2.moveVertical(addY);
        this.p3.moveVertical(addY);
    }

    public double triangleCircumference(){
        double distance1 = this.line1.distanceLine();
        double distance2 = this.line2.distanceLine();
        double distance3 = this.line3.distanceLine();
        return distance1 + distance2 + distance3;
    }

    public double triangleArea(){
        double s = (this.line1.distanceLine() + this.line2.distanceLine() + this.line3.distanceLine()) / 2;
        return Math.pow(s * ((s - this.line1.distanceLine()) * (s - this.line2.distanceLine()) * (s - this.line3.distanceLine())), 0.5);

    }

    public String toString(){
        return ("(" + this.p1.getxCoordinate() + ", " + this.p1.getyCoordinate() + ") " + "(" + this.p2.getxCoordinate() + ", " + this.p2.getyCoordinate() + ") " + "(" + this.p3.getxCoordinate() + ", " + this.p3.getyCoordinate() + ")");
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public Point getP3() {
        return p3;
    }

    public void setP1(Point p1) {
        this.p1 = p1;
    }

    public void setP2(Point p2) {
        this.p2 = p2;
    }

    public void setP3(Point p3) {
        this.p3 = p3;
    }
}
