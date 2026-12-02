public class Line implements Move{
    public Point p1;
    public Point p2;

    public Line(Point p1, Point p2){
        this.p1 = p1;
        this.p2 = p2;
    }

    @Override
    public void moveHorizontal(double addX) {
        this.p1.moveHorizontal(addX);
        this.p2.moveHorizontal(addX);
    }

    @Override
    public void moveVertical(double addY) {
        this.p1.moveVertical(addY);
        this.p2.moveVertical(addY);
    }

    public double distanceLine(){
        double diffx = Math.abs(this.p2.getxCoordinate() - this.p1.getxCoordinate());
        double diffy = Math.abs(this.p2.getyCoordinate() - this.p1.getyCoordinate());
        return Math.hypot(diffx, diffy);
    }

    public void lineTimesScalar(double scalar){
        double diffx = this.p2.getxCoordinate() - this.p1.getxCoordinate();
        double diffy = this.p2.getyCoordinate() - this.p1.getyCoordinate();

        this.p2.setxCoordinate(this.p1.getxCoordinate() + (diffx * scalar));
        this.p2.setyCoordinate(this.p1.getyCoordinate() + (diffy * scalar));
    }

    public boolean checkIfLinesParallel(Line line1){
        double diffx1 = this.p2.getxCoordinate() - this.p1.getxCoordinate();
        double diffy1 = this.p2.getyCoordinate() - this.p1.getyCoordinate();

        double diffx2 = line1.p2.getxCoordinate() - line1.p1.getxCoordinate();
        double diffy2 = line1.p2.getyCoordinate() - line1.p1.getyCoordinate();

        double k1 = diffy1 * diffx2;
        double k2 = diffy2 * diffx1;
        return k1 == k2;

    }



}
