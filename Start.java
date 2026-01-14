import java.util.Scanner;
public class Start{
public static void main(String[] args){
int n,fact;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
System.out.println( + n);

int[] arr = new int[n];
for(int i = 0;i<n;i++){
arr[i] = sc.nextInt();
}

for(int i=0;i<=n/2;i++)
{
fact = arr[n-i-1];
arr[n-i-1] = arr[i];
arr[i] = fact;

}
for(int i = 0;i<n;i++){
System.out.println( + arr[i]);
}
}
}

