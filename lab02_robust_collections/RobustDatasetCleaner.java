package lab02_robust_collections;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
public class RobustDatasetCleaner {
    private static final double MIN_RANGE=-1000.0;
    private static final double MAX_RANGE=1000.0;
    public static Set<Point>cleanAndLoad(String path){
        Set<Point>validPoints=new HashSet<>();
        File file=new File(path);
        int lineNum=0;
        try(BufferedReader reader=new BufferedReader(new FileReader(file))){
            String line;
            while((line=reader.readLine())!=null){
                lineNum++;
                line=line.trim();
                if(line.isEmpty()){
                    continue;
                }
                try{
                    Point p=parseLine(lineNum,line);
                    validPoints.add(p);
                }catch(CorruptedDataException|OutOfRangeException e){
                    System.err.println("[警告]"+e.getMessage()+"->已自动隔离跳过");
                }
            }
        }catch(IOException e){
            System.err.println("[致命错误]文件访问失败:"+e.getMessage());
        }
        return validPoints;
    }
    private static Point parseLine(int lineNum,String line)throws CorruptedDataException,OutOfRangeException{
        String[]parts=line.split("\\s+");
        if(parts.length!=2){
            throw new CorruptedDataException(lineNum,"坐标数量不对,需要x y个数值");
        }
        double x,y;
        try{
            x=Double.parseDouble(parts[0]);
            y=Double.parseDouble(parts[1]);
        }catch(NumberFormatException ex){
            throw new CorruptedDataException(lineNum,"无法解析为数字:"+line);
        }
        if(x<MIN_RANGE||x>MAX_RANGE||y<MIN_RANGE||y>MAX_RANGE){
            throw new OutOfRangeException(lineNum,String.format("坐标(%.1f,%.1f)超出量程[-1000,1000]",x,y));
        }
        return new Point(-1,x,y);
    }
}
