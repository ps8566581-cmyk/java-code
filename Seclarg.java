import java.util.Scanner;
public class Seclarg{

public static void main(String[] args){

int n;
Scanner sc = new Scanner(System.in);
n = sc.nextInt();
int[] a = new int[n];

for(int i =0 ;i<n;i++){
a[i] = sc.nextInt();
}
int max = a[0],min = a[0];
for(int i =1;i<n;i++)
{
if(max<a[i])
max = a[i];

if(min > a[i]);
min =a[i];
}
int seclarge = min ;
for(int i =0 ;i<a.length;i++)
{
if(a[i] != max)
{
if(seclarge < a[i])
seclarge = a[i];
}
}
System.out.println(+max);
System.out.println( +min);

System.out.println(+seclarge);

}
}

