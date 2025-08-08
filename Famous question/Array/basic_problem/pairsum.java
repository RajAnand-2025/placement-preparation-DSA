import java.util.Arrays;
import java.util.Scanner;

public class pairsum {
    public static boolean ispairsum(int arr[],int target){
        Arrays.sort(arr);
        int n=arr.length;
        int left=0;
        int right=n-1;
        while (left<=right) {
            if(arr[left]+arr[right]==target){
                return true;

            }
            else if (arr[left]+arr[right]<target) {
                left++;
                
            }
            else{
                right--;
            }
            
        }
        return false;
    }
    public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
            
        }
        int target=sc.nextInt();
       boolean ans= ispairsum(arr,target);

       System.out.println(ans);
    }
    
}
