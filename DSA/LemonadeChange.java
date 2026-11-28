class Main {
    public static void main(String[] args) {
        int[] bills = {5, 5, 5, 10, 20};
        int five = 0, ten = 0;
        boolean result = true;

        for (int i = 0; i < bills.length; i++) {
            if (bills[i] == 5) {
                five++;
            }
            else if (bills[i] == 10) {
                if (five > 0) {
                    five--;
                    ten++;
                } else {
                    result = false;
                    break;
                }
            }
            else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                }
                else if (five >= 3) {
                    five = five - 3;
                }
                else {
                    result = false;
                    break;
                }
            }
        }

        System.out.println(result);
    }
}
