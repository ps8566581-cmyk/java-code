import java.util.Scanner;
 public class Testbinarysearch{
public static void main(String[] args){
Scanner sc = new Scanner(System.in); 
 int n;
n = sc.nextInt();
int[] a = new int[n] ;
boolean flag = true;
for(int i =0;i<a.length ;i++){
a[i] = sc.nextInt();
}


    for(int i = 0;i<n;i++)
     {
       for(int j = 0 ;j < n-1-i;j++)
         {
            if(a[j]>a[j+1])
            {
              int t = a[j];
              a[j] = a[j+1];
              a[j+1] = t;
            }
         }
      }
System.out.println("Enter the Key : ");
int  key; 
 key = sc.nextInt();
int l = 0,h = n - 1;

while(l<=h){

int mid = (l+h)/2;

if(a[mid] == key ){
flag = false;
break;
}
else if(a[mid] > key)
h = mid-1;
else
l = mid +1;
}

if(flag)
System.out.println("Not Found !!");
else
System.out.println("Found !!");
}
}











