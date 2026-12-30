import java.util.Scanner;
import java.util.Arrays;

public class Array1 {

    public int[] buildArray(int[] arr) {

        int n = arr.length;
        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = arr[arr[i]];
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Size Of Sample Array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Elements Into Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Array1 a = new Array1();
        int[] ans = a.buildArray(arr);
        System.out.println("Given Sample Array: " + Arrays.toString(arr));
        System.out.println("New Build Array: " + Arrays.toString(ans));

        sc.close();
    }
}