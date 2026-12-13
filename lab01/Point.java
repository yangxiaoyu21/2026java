package lab01;

public class Point {
    private int id;
    private double x;
    private double y;
    public Point(int id,double x,double y){
        this.id=id;
        this.x=x;
        this.y=y;
    }
    public int getId(){return id;}
    public double getX(){return x;}
    public double getY(){return y;}
    @Override 
    public String toString(){
        return String.format("Point{id=%id,x=%.2f,y=%.2f}",id,x,y);
    }
}
