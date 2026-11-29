class Main {
    static String[] keys = {
        "", "", "abc", "def", "ghi", "jkl",
        "mno", "pqrs", "tuv", "wxyz"
    };

    static void find(String digits, int i, String s) {
        if (i == digits.length()) {
            System.out.println(s);
            return;
        }

        String letters = keys[digits.charAt(i) - '0'];

        for (int j = 0; j < letters.length(); j++) {
            find(digits, i + 1, s + letters.charAt(j));
        }
    }

    public static void main(String[] args) {
        find("23", 0, "");
    }
}
