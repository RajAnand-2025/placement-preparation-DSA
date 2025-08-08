
import java.util.*;

public class reversekpostion {
    public static void reversek(int arr[],int k){
        
        int n=arr.length;
        k=k%n;
        
            reverse(arr,0,n-1);
            reverse(arr, 0, k-1);
            reverse(arr, k, n-1);



            
        

    }
    private static void reverse(int arr[],int i,int j){
        
        while (i<j) {
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
            
        }


    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

            
        }
        int k=sc.nextInt();
        // System.out.println("Original array: " + Arrays.toString(arr));
        reversek(arr, k);
       
        System.out.println(Arrays.toString(arr));

    }

    
}