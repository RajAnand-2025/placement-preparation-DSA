import java.util.Scanner;

public class sumevenoddcount {
    public static int countevenodd(int arr[]){
        int even=0;
        int odd=0;
        for (int num : arr) {
            if((num&1)==0){
                even++;
            }
            else{
                odd++;
            }
            
        }
        return odd;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
            
        }
        int ans=countevenodd(arr);
        System.out.println(ans);

    }
    
}
