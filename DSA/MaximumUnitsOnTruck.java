import java.util.Arrays;

class Main {
    public static void main(String[] args) {
        int[][] boxTypes = {{1, 3}, {2, 2}, {3, 1}};
        int truckSize = 4;
        int units = 0;

        Arrays.sort(boxTypes, (a, b) -> b[1] - a[1]);

        for (int i = 0; i < boxTypes.length; i++) {
            int count = Math.min(boxTypes[i][0], truckSize);

            units += count * boxTypes[i][1];
            truckSize -= count;

            if (truckSize == 0)
                break;
        }

        System.out.println(units);
    }
}
