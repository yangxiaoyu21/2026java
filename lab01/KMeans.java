package lab01;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class KMeans {
    private int k;
    private DistanceMetric metric;
    private List<Cluster> clusters;
    public KMeans(int k,DistanceMetric metric){
        this.k=k;
        this.metric=metric;
        clusters=new ArrayList<>();
    }
    public void fit(List<Point>points,int maxIter,double tol){
        clusters.clear();
        for(int i=0;i<k;i++){
            Point origin=points.get(i);
            Point copy=new Point(-1,origin.getX(),origin.getY());
            clusters.add(new Cluster(copy));
        }
        for(int iter=0;iter<maxIter;iter++){
            for(Cluster c:clusters){
                c.clear();
            }
            for(Point p:points){
                Cluster bestCluster=clusters.get(0);
                double minDist=metric.calculate(p,bestCluster.getCentroid());
                for(Cluster c:clusters){
                    double d=metric.calculate(p,c.getCentroid());
                    if(d<minDist){
                        minDist=d;
                        bestCluster=c;
                    }
                }
                bestCluster.addPoint(p);
            }
            List<Point>oldCentroids=new ArrayList<>();
            for(Cluster c:clusters){
                oldCentroids.add(new Point(-1,c.getCentroid().getX(),c.getCentroid().getY()));
                c.updateCentroid();
            }
            double moveSum=0.0;
            for(int i=0;i<k;i++){
                Point old=oldCentroids.get(i);
                Point now=clusters.get(i).getCentroid();
                moveSum+=metric.calculate(old,now);
            }
            System.out.printf("迭代%d,质心总移动距离；%。4f%n",iter+1,moveSum);
            if(moveSum<tol){
                System.out.println("达到收敛阈值，停止迭代");
                break;
            }
        }
    }
    public List<Cluster>getClusters(){
        return clusters;
    }
    public static List<Point> loadPoints(String filePath) throws IOException{
        List<Point> list=new ArrayList<>();
        try(BufferedReader br=new BufferedReader(new FileReader(filePath))){
            String line;
            int id=0;
            while((line=br.readLine())!=null){
                line=line.trim();
                if(line.isEmpty())continue;
                String[]parts=line.split("\\s+");
                double x=Double.parseDouble(parts[0]);
                double y=Double.parseDouble(parts[1]);
                list.add(new Point(id++,x,y));
            }
        }
        return list;
    }
}
