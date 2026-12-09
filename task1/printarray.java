import java.util.Scanner;
public class printarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of an array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements into an array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
             System.out.println("arr[" + i + "] = " + arr[i]);
        }
    }
}
//Time Complexity: (O(n)
//Space Complexity: (O(n)
