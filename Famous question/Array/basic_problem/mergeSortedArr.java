// package basic_problem;

import java.util.Scanner;

public class mergeSortedArr {
    public static int[]mergesortedarray(int arr1[],int arr2[]){
        int n=arr1.length;
        int m=arr2.length;
        int mergearr[]=new int[n+m];
        int i=0;
        int j=0;
        int k=0;

        while(i<n&&j<m){
            if(arr1[i]<arr2[j]){
                mergearr[k]=arr1[i];
                i++;
            }
            else{
                mergearr[k]=arr2[j];
                j++;
            }
            k++;


        }
        while (i<n) {
            mergearr[k]=arr1[i];
            i++;
            k++;
            
        }
        while (j<m) {
            mergearr[k]=arr2[j];
            j++;
            k++;
            
        }
        return mergearr;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr1[]=new int[n];
        for (int i = 0; i < arr1.length; i++) {
            arr1[i]=sc.nextInt();

            
        }
        int m=sc.nextInt();
        int arr2[]=new int[m];
        for (int i = 0; i < arr2.length; i++) {
            arr2[i]=sc.nextInt();
            
        }
        int []mergearr=mergesortedarray(arr1,arr2);
        for (int val : mergearr) {
            System.out.println(val+" ");
            
        }

    }
    
}
