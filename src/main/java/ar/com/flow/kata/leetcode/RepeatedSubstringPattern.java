package ar.com.flow.kata.leetcode;

public class RepeatedSubstringPattern {
    public boolean repeatedSubstringPattern(String s) {
        if (s.length() == 1) {
            return true;
        }
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j < s.length(); j++) {
                String sub = s.substring(i, j);
                if (s.length() % sub.length() == 0) {
                    int count = s.length() / sub.length();
                    String repeatedSub = sub.repeat(count);
                    if (repeatedSub.equals(s)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}