public class ScaleneTriangle extends Triangle{

    public ScaleneTriangle(Point p1, Point p2, Point p3){
        super(p1, p2, p3);
        checkLines();

    }

    public void checkLines(){
        if (this.line1.distanceLine() != this.line2.distanceLine() && this.line2.distanceLine() != this.line3.distanceLine() && this.line3.distanceLine() != this.line1.distanceLine()){
            return;

        }
        else {
            throw new IllegalArgumentException("Choose new point. Traingle must have different different side lengths");
        }

    }





}
