public class number{
  public static void main(String[] args){
    int n = 8;
    int[] a = new int[] {4,9,1,0,-2,3,-7,8};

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
     for(int i = 0;i<n;i++) 
      {
        System.out.println( +a[i]);
      }

}
}