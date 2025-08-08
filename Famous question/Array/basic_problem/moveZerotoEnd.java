import java.util.*;

public class moveZerotoEnd {
    public static void movezero(int arr[]){
        int n=arr.length;
        int i=0;
        int j=0;
        for(i=0;i<n;i++){
            if(arr[i]!=0){
                arr[j]=arr[i];
                j++;
            }

        }
        while(j<n){
            arr[j]=0;
            j++;
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

            
        }
        movezero(arr);
       System.out.println(Arrays.toString(arr));

    }
    
}
