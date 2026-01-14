import java.util.Scanner;

public class evenorodd{
    public static void main(String[] args){
	
	int num;
	Scanner sc = new Scanner(System.in);
				
	System.out.println("Enter the Number : ");
	num =sc.nextInt();
	
	if(num % 2 == 0)
	System.out.println("The number is even");
	
	else
	System.out.println("The number is odd");
    }
}