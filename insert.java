import java.util.Scanner;

import java.util.Arrays;
public class insert{

public static void main(String[] args){


int n;
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number ");
n = sc.nextInt();
int[] a = new int[n+1];

System.out.println("Enter Array Element ");
for(int i=0;i<n;i++)
{
a[i] = sc.nextInt();
}

System.out.println("Enter a position where to insert : ");
int pos = sc.nextInt();
System.out.println("Enter  a number which want to insert : ");
int num = sc.nextInt();
for(int i =n;i>=pos;i--)
{
a[i] =a[i-1];
}
a[pos-1]=num;
Arrays.stream(a).forEach(System.out::println);        
}
}
