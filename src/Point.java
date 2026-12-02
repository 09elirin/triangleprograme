public class Point implements Move {
    private double xCoordinate;
    private double yCoordinate;

    public Point(double xCoordinate, double yCoordinate){
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    public double distanceToOrigo(){
        double result = Math.hypot(this.xCoordinate, this.yCoordinate);
        return result;
    }

    @Override
    public void moveHorizontal(double addX){
        this.xCoordinate += addX;
    }

    @Override
    public void moveVertical(double addY){
        this.yCoordinate += addY;
    }

    public double getxCoordinate() {
        return xCoordinate;
    }

    public double getyCoordinate() {
        return yCoordinate;
    }

    public void setxCoordinate(double xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public void setyCoordinate(double yCoordinate) {
        this.yCoordinate = yCoordinate;
    }
}

