import java.util.Scanner;

public class Factors{
    public static void main(){
	
	int n,i;

	Scanner sc = new Scanner(System.in);

	System.out.println("Enter the number :");
	n = sc.nextInt();

	for( i = 1;i<=n;i++){
	if(n % i == 0)
	System.out.println("The factor of the given number is :" +i);
	}

	i=1;

	while(i<=n){
	if(n % i == 0){
	System.out.println("The factor of the given number is :" +i);
	i++;
	}
	}
    }
}