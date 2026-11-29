import java.util.*;

class Main {
    static void find(int[] arr, int i) {
        if (i == arr.length) {
            System.out.println(Arrays.toString(arr));
            return;
        }

        for (int j = i; j < arr.length; j++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            find(arr, i + 1);

            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        find(arr, 0);
    }
}
