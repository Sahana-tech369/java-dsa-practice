import java.util.*;

class Main {
    static void find(int[] a, int i, int sum, List<Integer> list) {
        if (sum == 7) {
            System.out.println(list);
            return;
        }

        if (sum > 7 || i == a.length) return;

        list.add(a[i]);
        find(a, i, sum + a[i], list);

        list.remove(list.size() - 1);
        find(a, i + 1, sum, list);
    }

    public static void main(String[] args) {
        int[] a = {2, 3, 6, 7};
        find(a, 0, 0, new ArrayList<>());
    }
}
