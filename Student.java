import java.util.Scanner;
public class TestStudent{
public static void main(String[] args){
Student s = new Student();
Scanner sc =  new Scanner(System.in);
System.out.println("Enter a Student informatin");

System.out.println("Roll Number:");
s.roll = sc.nextInt();

System.out.println("Name :");
s.name = sc.next();

System.out.println("Marks");
s.marks = sc.nextFloat();

System.out.println("Roll Number"+s.roll);
System.out.println("Name       "+s.nme);
System.out.println("Marks      "+s.marks);
}
}