public class Main {
    public static void main(String[] args) {
        String str1 = "J@va the be$t!123";
        String str2 = "1abcdefgh@@@lol!!!!_sampletext";
        String str3 = "4ndreyKul4g1nTheBe$t!";
        System.out.println(reverseLetter(str1)); //t@eb eht av$J!123
        System.out.println(reverseLetter(str2)); //1txetelpm@@@asl!!!!_olhgfedcba
        System.out.println(reverseLetter(str3)); //4teBehTng4l1uKyerd$n!
        
    }
    public static String reverseLetter(String str) {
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
