package org.example.reverse;

public class ReverseLetter {
    public String reverseLetter(String str) {
        if (str == null) {
            return null;
        }
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (Character.isLetter(chars[left])) {
                while (!Character.isLetter(chars[right])) {
                    right--;
                }
                char tmp = chars[left];     // меняем местами края
                chars[left] = chars[right];
                chars[right] = tmp;
                right--;
            }
            left++;
        }
        return new String(chars);
    }
}