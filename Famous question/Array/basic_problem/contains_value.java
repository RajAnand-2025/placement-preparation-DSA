import java.util.*;

public class contains_value {

    public static boolean containsvalue(int[] arr, int value) {
        Map<Integer, Integer> mp = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            mp.put(arr[i], 1); // Fill the map with array values
        }

        
        return mp.containsKey(value);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int target = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        if (containsvalue(arr, target)) {
            System.out.println(target + " found");
        } else {
            System.out.println(target + " not found");
        }

        sc.close();
    }
}
