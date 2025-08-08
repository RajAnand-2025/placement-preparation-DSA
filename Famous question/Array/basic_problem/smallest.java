import java.util.Scanner;

public class smallest {
    public static int smallestno(int arr[]){
        int n=arr.length;
        int min=Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min){
                min=arr[i];
                

            }
            
        }
        return min;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

            
        }
        int ans=smallestno(arr);
        System.out.println("The smallest no is: "+ ans);
    }
    
}
