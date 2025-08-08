// package basic_problem;

import java.util.Scanner;

public class sortedArray {
    public static boolean isSorted(int arr[]){
        int n=arr.length;
        for (int i = 0; i < arr.length-1; i++) {
            if(arr[i]>arr[i+1]){
                return false;
            }
            
        }
        return true;
        

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
            
            
        }
        isSorted(arr);
        if(isSorted(arr)){
            System.out.println("sorted");
        }
        else{
            System.out.println("not sorted");
        }
        
    }
    
}
