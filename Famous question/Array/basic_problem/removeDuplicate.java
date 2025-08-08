

import java.util.Scanner;

public class removeDuplicate {
    public static int remove_duplicate(int []arr){
         int n=arr.length;
        if(n==0){
            return 0;
        }
       
        int j=1;
        for (int i = 1; i < n; i++) {
            if(arr[i]!=arr[j-1]){
                arr[j]=arr[i];
                j++;
            }

            
        }
        return j;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
            
        }
        int newLength=remove_duplicate(arr);
        System.out.println(newLength);
        for (int i = 0; i < newLength; i++) {
            System.out.println(arr[i]+" ");
            
        }
    
    }
    
}
