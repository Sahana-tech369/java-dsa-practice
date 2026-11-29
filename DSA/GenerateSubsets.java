import java.util.*;

class Main {
    static void find(int[] arr, int i, List<Integer> list) {
        if (i == arr.length) {
            System.out.println(list);
            return;
        }

        list.add(arr[i]);
        find(arr, i + 1, list);

        list.remove(list.size() - 1);
        find(arr, i + 1, list);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        find(arr, 0, new ArrayList<>());
    }
}
