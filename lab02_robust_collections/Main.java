package lab02_robust_collections;
import java.util.*;
public class Main {
    public static void main(String[] args){
        String filePath="corrupted_points.txt";
        Set<Point>pointSet=RobustDatasetCleaner.cleanAndLoad(filePath);
        System.out.println("\n=====清洗完成，有效独立点数量:"+pointSet.size()+"=====");
        for(Point p:pointSet){
            System.out.println(p);
        }
        Map<String,List<Point>>quadrantMap=new HashMap<>();
        quadrantMap.put("Q1",new ArrayList<>());
        quadrantMap.put("Q2",new ArrayList<>());
        quadrantMap.put("Q3",new ArrayList<>());
        quadrantMap.put("Q4",new ArrayList<>());
        quadrantMap.put("Q0",new ArrayList<>());
        for(Point p:pointSet){
            double x=p.getX();
            double y=p.getY();
            String key;
            if(x>0&&y>0)key="Q1";
            else if(x<0 && y>0)key="Q2";
            else if(x<0 && y<0)key="Q3";
            else if(x>0 && y<0)key="Q4";
            else key="Q0";
            quadrantMap.get(key).add(p);
        }
        System.out.println("\n=====按象限分组，组内X降序=====");
        for(Map.Entry<String,List<Point>>entry:quadrantMap.entrySet()){
            List<Point>list=entry.getValue();
            list.sort((a,b)->Double.compare(b.getX(),a.getX()));
            System.out.println(entry.getKey()+":"+list);
        }
    }
}
