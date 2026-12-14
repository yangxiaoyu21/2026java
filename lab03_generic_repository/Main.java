package lab03_generic_repository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class Main {
    public static void main(String[]args){
        GenericRepository<Point>pointRepo=new GenericRepository<>();
        pointRepo.add(new Point(1,1.0,2.0));
        pointRepo.add(new Point(2,5.0,8.0));
        try{
            pointRepo.save("points.dat");
        }catch(IOException e){
            e.printStackTrace();
        }
        GenericRepository<Point>pointRepoLoad=new GenericRepository<>();
        try{
            pointRepoLoad.load("points.dat");
            System.out.println("加载后的Point集合:");
            for(Point p:pointRepoLoad.getAll()){
                System.out.println(p);
            }
        }catch(IOException|ClassNotFoundException e){
            e.printStackTrace();
        }
        GenericRepository<StudentRecord> stuRepo=new GenericRepository<>();
        stuRepo.add(new StudentRecord(1001,"ZhangSan",88.5));
        stuRepo.add(new StudentRecord(1002,"LiSi",92.0));
        try{
            stuRepo.save("students.dat");
        }catch(IOException e){
            e.printStackTrace();
        }
        GenericRepository<StudentRecord>stuRepoLoad=new GenericRepository<>();
        try{
            stuRepoLoad.load("students.dat");
            System.out.println("\n加载后的Student集合:");
            for(StudentRecord s:stuRepoLoad.getAll()){
                System.out.println(s);
            }
        }catch(IOException|ClassNotFoundException e){
            e.printStackTrace();
        }
        List<Point>srcList=new ArrayList<>();
        srcList.add(new Point(3,3.3,4.4));
        pointRepo.addAllFrom(srcList);
        List<Object>destList=new ArrayList<>();
        pointRepo.exportTo(destList);
        System.out.println("\nexport导出集合大小:"+destList.size());
    }
}
