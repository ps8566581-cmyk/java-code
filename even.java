
public class even{
public static void main(String[] args){

int[] a = new int[] {6,9,5,2,3,9};
int[] b = new int[]{1,2,3,4,5,6};
int j=0;

for(int i = 0;i<a.length;i++)
 {
   if(a[i]%2 != 0)
    {
      b[j] = a[i];
      j++;
    }

 }
for(int i = 0;i<j;i++)
 {
   System.out.println( + b[i]);
 }
}
}