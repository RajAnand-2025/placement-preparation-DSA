import java.util.Arrays;
import java.util.Scanner;

class reverse_array

{
    // public static void reverse(int arr[]){
        //approach 1:
        // int n=arr.length;
        // if(n<0){
        //     return ;
        // }
        // int i=0;
        // int j=n-1;
        // while (i<j) {
        //     int temp=arr[i];
        //     arr[i]=arr[j];
        //     arr[j]=temp;
        //     i++;
        //     j--;
        public static int[]reverse(int []arr){
        int n=arr.length;
        int reversearr[]=new int[n];
        int j=n-1;
        
        for (int i = 0; i<n; i++) {
            reversearr[i]=arr[n-1-i];
            
        }






        return reversearr;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();

            
        }
        // System.out.println("original array: "+Arrays.toString(arr));
        // reverse(arr);
        // System.out.println("reverse array: "+Arrays.toString(arr));
        int reversearr[]=reverse(arr);
        System.out.print("reversearr");
        for (int i = 0; i < reversearr.length; i++) {
           System.out.print(reversearr[i]+" ");
            
        }
    }
}














