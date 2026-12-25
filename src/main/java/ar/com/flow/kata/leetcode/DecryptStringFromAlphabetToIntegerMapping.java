package ar.com.flow.kata.leetcode;

/**
 * https://leetcode-in-java.github.io/src/main/java/g1301_1400/s1309_decrypt_string_from_alphabet_to_integer_mapping/
 */
public class DecryptStringFromAlphabetToIntegerMapping {
    public String freqAlphabets(String s) {
        StringBuilder builder = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            if (s.charAt(i) == '#') {
                decryptor(builder, i - 1, i - 2, s);
                i -= 3;
            } else {
                char ch = (char) (s.charAt(i) - '0' + 96);
                builder.append(ch);
                i--;
            }
        }
        return builder.reverse().toString();
    }

    private void decryptor(StringBuilder builder, int a, int b, String s) {
        builder.append((char) (((s.charAt(b) - '0') * 10 + s.charAt(a) - '0') + 96));
    }
}