import java.util.*;



public class palendromeArray {
    public static void checkpalendromarr(int arr[]){
        int n=arr.length;
        int start=-0;
        int end=arr.length-1;
        while(start<end){
            if(arr[start]==arr[end]){
                System.out.println("yes");
                start++;
                end--;

            }
            else{
                System.out.println("no");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();

            
        }
        checkpalendromarr(arr);

    }
    
}
