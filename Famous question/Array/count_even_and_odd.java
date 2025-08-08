import java.util.Scanner;

public class count_even_and_odd {
    public static void evenodd(int arr[]){
    
       int  counteven=0;
       int countodd=0;
       



        for (int i = 0; i < arr.length; i++) {
            if(arr[i]%2==0){
                 counteven++;
            }
            countodd++;
           
            
        }
        System.out.println(counteven);
        System.out.println(countodd);
        

    }
    public static void main(String[] args) {
                Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        evenodd(arr);
        
        

    }
    
}
