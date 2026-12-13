package lab01;
import java.util.ArrayList;
import java.util.List;
public class Cluster {
    private Point centroid;
    private List<Point>members=new ArrayList<>();
    public Cluster(Point initialCentroid){
        this.centroid=initialCentroid;
    }
    public void addPoint(Point p){
        members.add(p);
    }
    public void clear(){
        members.clear();
    }
    public void updateCentroid(){
        if(members.isEmpty()){
            return;
        }
        double sumX=0,sumY=0;
        for(Point p:members){
            sumX+=p.getX();
            sumY+=p.getY();
        }
        this.centroid=new Point(-1,sumX/members.size(),sumY/members.size());
    }
    public Point getCentroid(){
        return centroid;
    }
    public List<Point> getMembers(){
        return members;
    }
}
