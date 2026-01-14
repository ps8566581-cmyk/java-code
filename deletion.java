import java.util.Scanner;

import java.util.Arrays;
public class deletion{

public static void main(String[] args){

int n;
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number ");
n = sc.nextInt();
int[] a = new int[n];

System.out.println("Enter Array Element ");
for(int i=0;i<n;i++)
{
a[i] = sc.nextInt();
}
System.out.println("Enter the element you want to delete :");
int num =sc.nextInt();

for(int i=0;i<n;i++){
if(a[i]==num){
for(int j=i;j<n-1;j++){
a[j]=a[j+1];
n--;
break;
}
}
}
System.out.println("Array after daletion : ");
Arrays.stream(a).forEach(System.out::println);          //array print 
}
}