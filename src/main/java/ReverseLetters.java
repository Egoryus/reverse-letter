public class ReverseLetters {

    public static String reverseLetter(String s) {
        if (s == null) {
            return "";
        }
        char[] charsArr = s.toCharArray();
        int left = 0;
        int right = charsArr.length - 1;

        while (left < right) {
            if (!Character.isLetter(charsArr[left])) {
                left++;
            } else if (!Character.isLetter(charsArr[right])) {
                right--;
            } else {
                char tmp = charsArr[left];
                charsArr[left] = charsArr[right];
                charsArr[right] = tmp;
                left++;
                right--;
            }
        }
        return new String(charsArr);
    }
}
