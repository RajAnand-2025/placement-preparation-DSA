import java.util.Scanner;

public class missing_No {
    public static int missing(int arr[],int n){
        
        
        

        
             int totalsum=(n*(n+1))/2;
             int sum=0;
             for (int i = 0; i < arr.length; i++) {
                sum+=arr[i];
                
             }
             return totalsum-sum;
            
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n-1];
        // System.out.println(n-1+n);
        for (int i = 0; i < n-1; i++) {
            arr[i]=sc.nextInt();
            
        }
        
        

        int ans=missing(arr,n);
        System.out.println(ans);
    }
    
}
