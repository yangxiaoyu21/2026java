import java.util.Random;
import java.util.Scanner;
public class PointDistanceCalc {
    private static final int POINT_COUNT=10000;
    private static int THREAD_NUM;
    static class Point{
            double x,y;
            Point(double x,double y){
            this.x=x;
            this.y=y;
        }
    }
    static class PointDistanceRowTask implements Runnable{
        private final Point[] points;
        private final double[][] distanceMatrix;
        private final int startRow;
        private final int endRow;
        public PointDistanceRowTask(Point[] points,double[][]distanceMatrix,int startRow,int endRow){
            this.points=points;
            this.distanceMatrix=distanceMatrix;
            this.startRow=startRow;
            this.endRow=endRow;
        }
        @Override 
        public void run(){
            for(int i=startRow;i<endRow;i++){
                Point p1=points[i];
                for(int j=0;j<POINT_COUNT;j++){
                    Point p2=points[j];
                    double dx=p1.x-p2.x;
                    double dy=p1.y-p2.y;
                    distanceMatrix[i][j]=Math.sqrt(dx*dx+dy*dy);
                }
            }
        }
    }
    public static double[][] calcSingleThread(Point[] points){
        double[][]dist=new double[POINT_COUNT][POINT_COUNT];
        for(int i=0;i<POINT_COUNT;i++){
            Point p1=points[i];
            for(int j=0;j<POINT_COUNT;j++){
                Point p2=points[j];
                double dx=p1.x-p2.x;
                double dy=p1.y-p2.y;
                dist[i][j]=Math.sqrt(dx*dx+dy*dy);
            }
        }
        return dist;
    }
    public static double[][] calcMultiThread(Point[] points)throws InterruptedException{
        double[][]dist=new double[POINT_COUNT][POINT_COUNT];
        Thread[]workers=new Thread[THREAD_NUM];
        int rowsPerThread=POINT_COUNT/THREAD_NUM;
        int remain=POINT_COUNT%THREAD_NUM;
        int curStart=0;
        for(int t=0;t<THREAD_NUM;t++){
            int assignRows=rowsPerThread+(t<remain?1:0);
            int curEnd=curStart+assignRows;
            Runnable task=new PointDistanceRowTask(points,dist,curStart,curEnd);
            workers[t]=new Thread(task,"RowWorker-"+t);
            workers[t].start();
            curStart=curEnd;
        }
        for(Thread w:workers){
            w.join();
        }
        return dist;
    }
    public static void main(String[] args)throws InterruptedException{
        Scanner sc=new Scanner(System.in);
        System.out.print("请输入线程数n: ");
        THREAD_NUM=sc.nextInt();
        sc.close();
        Random rand=new Random();
        Point[] pointArr=new Point[POINT_COUNT];
        for(int i=0;i<POINT_COUNT;i++){
            pointArr[i]=new Point(rand.nextDouble(),rand.nextDouble());
        }
        long t1=System.currentTimeMillis();
        calcSingleThread(pointArr);
        long t2=System.currentTimeMillis();
        System.out.println("【单线程串行耗时】:"+(t2-t1)+"ms");
        long t3=System.currentTimeMillis();
        calcMultiThread(pointArr);
        long t4=System.currentTimeMillis();
        System.out.println("【"+THREAD_NUM+"线程并发耗时】:"+(t4-t3)+"ms");
    }
}

