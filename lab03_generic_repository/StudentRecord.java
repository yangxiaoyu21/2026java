package lab03_generic_repository;
import java.io.Serializable;
public class StudentRecord implements Serializable{
    private static final long serialVersionUID=1L;
    private int stuId;
    private String name;
    private double score;
    public StudentRecord(int stuId,String name,double score){
        this.stuId=stuId;
        this.name=name;
        this.score=score;
    }
    public int getStuId(){return stuId;}
    public String getName(){return name;}
    public double getScore(){return score;}
    @Override
    public String toString(){
            return "StudentRecord{stuId="+stuId+",name='"+name+"',score="+score+"}";
    }
}
