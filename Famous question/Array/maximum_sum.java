import java.util.*;
class maximum_sum{
    public static int max(int arr[]){
        int n=arr.length;
        int maxi=Integer.MIN_VALUE;
        
        for(int i=0;i<n;i++){
            if(arr[i]>maxi){
                maxi=arr[i];
            }


            


        }
        return maxi;
    }
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int ans=max(arr);
        System.out.println(ans);
        

    }

}