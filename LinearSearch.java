public class LinearSearch {
    // Function for Linear Search
    public static int linearSearch(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i; // agar element mil jata hai to uska index return karo
            }
        }
        return -1; // agar element nahi mila
    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int target = 30;

        int result = linearSearch(arr, target);

        if (result != -1) {
            System.out.println("Element " + target + " found at index " + result);
        } else {
            System.out.println("Element not found");
        }
    }
}
