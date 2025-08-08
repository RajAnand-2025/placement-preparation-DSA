 import java.util.*;
 class kadane_Algorithm{
    public static int maxsum(int arr[]){
        int n=arr.length;
        int current_sum=0;
            int maximum_sum=0;

        for (int i = 0; i <n; i++) {
            current_sum=Math.max(arr[i],current_sum+arr[i]);
            maximum_sum=Math.max(maximum_sum, current_sum);
            
            
        }
        return maximum_sum;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();

            
        }
        int ans=maxsum(arr);
        System.out.println(ans);

    }
    
}