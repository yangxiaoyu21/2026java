package lab02_robust_collections;

public class OutOfRangeException extends Exception{
    private final int lineNumber;
    public OutOfRangeException(int line,String msg){
        super("第"+line+"行数据解析失败:"+msg);
        this.lineNumber=line;
    }
    public int getLineNumber(){
        return lineNumber;
    }
}
