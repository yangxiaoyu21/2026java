package lab01;
import java.io.IOException;
import java.util.List;
public class Main {
    public static void main(String[] args)throws IOException{
        List<Point>pointList=KMeans.loadPoints("input_points.txt");
        int K=2;
        int maxIter=100;
        double tol=1e-4;
        System.out.println("=========欧式距离策略=========");
        KMeans kmEuclid=new KMeans(K,new EuclideanDistance());
        kmEuclid.fit(pointList,maxIter,tol);
        for(int i=0;i<kmEuclid.getClusters().size();i++){
            Cluster c=kmEuclid.getClusters().get(i);
            System.out.printf("【簇%d】质心%s,成员数量:%d%n",
                   i,c.getCentroid(),c.getMembers().size());
            System.out.println("成员点:"+c.getMembers());
        }
        System.out.println("\n========曼哈顿距离策略=========");
        KMeans kmManhattan=new KMeans(K,new ManhattanDistance());
        kmManhattan.fit(pointList,maxIter,tol);
        for(int i=0;i<kmManhattan.getClusters().size();i++){
            Cluster c=kmManhattan.getClusters().get(i);
            System.out.printf("【簇%d】质心%s,成员数量:%d%n",
                i,c.getCentroid(),c.getMembers().size());
            System.out.println("成员点:"+c.getMembers());
        }
    }
}
