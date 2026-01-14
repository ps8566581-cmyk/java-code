import java.util.Scanner;

public class Key{

public static void main(String[] args)
{
int[] arr = new int[] {1,2,3,4,5,8,6,4};
boolean flag = true;
int keys = 8;
for(int i=0;i<arr.length;i++){
if(arr[i] == keys)
{
flag = false;
break;
}
}
if(flag)
{
System.out.println("Not Found");
}
else
System.out.println("Found");

}
}