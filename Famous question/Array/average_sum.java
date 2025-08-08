import java.util.Scanner;

public class average_sum {
    public static int avg(int arr[]){
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
            
        }
        return sum/arr.length;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int ans=avg(arr);
        System.out.println(ans);
        

    }
    
}
