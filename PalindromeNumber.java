import java.util.Arrays;

public class PalindromeNumber {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String s = Integer.toString(x);

        int[] tablicaCyfr = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            tablicaCyfr[i] = Character.getNumericValue(s.charAt(i));
        }

        int[] tablicaCyfrOdwrotna = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            tablicaCyfrOdwrotna[i] = tablicaCyfr[s.length() - 1 - i];
        }

        return Arrays.equals(tablicaCyfr, tablicaCyfrOdwrotna);
    }
}
