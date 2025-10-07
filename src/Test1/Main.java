package Test1;

public class Main {
    private final int studentId;
    private final String studentName;

    public Main(int studentId,String studentName){
        this.studentId=studentId;
        this.studentName=studentName;
    }

    public int getStudentId(){
        return studentId;
    }
    public String getStudentName(){
        return studentName;
    }
    public String toString(){
        return studentId+" "+studentName;
    }
    public static void main(String[] args){
        Main user = new Main(201,"Ywet Nu Wai");
        System.out.println(user.toString());
    }
}
