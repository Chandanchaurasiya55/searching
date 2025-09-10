import java.util.Scanner;

public class BinarySearch {
    public static int binarySearch(int arr[], int target) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {    /// 45 56 67 78 89
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                return mid; // element mil gaya
            } else if (arr[mid] < target) {
                low = mid + 1; // right side
            } else {
                high = mid - 1; // left side
            }
        }
        return -1; // element nahi mila
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // User se array size lena
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        // User se array elements lena (sorted form me)
        System.out.println("Enter " + n + " sorted elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // User se search element lena
        System.out.print("Enter element to search: ");
        int target = sc.nextInt();

        // Binary Search call karna
        int result = binarySearch(arr, target);

        // Output
        if (result != -1) {
            System.out.println("Element " + target + " found at index " + result);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}

