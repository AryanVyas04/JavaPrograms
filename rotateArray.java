// Java program to rotate array intital approach 
// high time complexity O(d*n)
class Main {
    public static void main(String[] args) {

        int a[] = {2,3,4,5,6,8,9};   //5
        int d = 5 ;
        for(int i=0;i<d;i++)
        {
            int first = a[0];
            for(int j=0;j<a.length-1;j++){
            {
                int temp = a[j];
                a[j] = a[j+1];
                a[j+1] = temp;
            }
           // a[a.length-1] = first;
       //     System.out.print(a[j]+"->"+j+" ");
            }
             
            //System.out.print(a[i]);
        }
        for(int x : a)
        {
            System.out.print(x);
        }
    }
}
