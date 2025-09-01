import java.util.Scanner;

class Student{
    private int studentid;
    private String name;
    private float cgpa;
    public static String universityName;

    public Student(){
        studentid = 404;
        name = "Unknown";
        cgpa = 404f;
    }
    public Student(int a,String b, float c ){
        studentid = a;
        name = b;
        cgpa = c;
    }
    public void setValue(int a , String b,float c){
        studentid = a;
        name = b;
        cgpa = c;
    }
    public int getStudentid(){
        return studentid;
    }
    public String getName(){
        return name;
    }
    public float getCgpa(){
        return cgpa;
    }

    public void getValue(Scanner abc){
        System.out.println("Enter Student ID");
        int a = abc.nextInt();
        abc.nextLine();
        System.out.println("Enter Student Name");
        String b = abc.nextLine();
        System.out.println("Enter Student Cgpa");
        float c = abc.nextFloat();
        setValue( a , b , c);
    }
    public void display(){
        System.out.println("Student id : "+getStudentid()+"\n"+"Name is: "+ getName()+"\n"+"Cpga: "+getCgpa()+"\n");
    }
}
public class Assign1 {
    public static void main(String[] args) {
       Scanner abc = new Scanner(System.in);
        Student s1 = new Student();
        s1.getValue(abc);
        s1.display();

        Student.universityName = "Comsat University Islamabad";
        System.out.println("University Name: "+Student.universityName);

        System.out.println(" ");
        Student s2 = new Student(2,"Asad",3.36f);
        s2.display();
    }
}
