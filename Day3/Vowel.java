public class Vowel {
    public static void main(String[] args) {
        String word = "education";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if ((ch == 'a') || (ch == 'e') || (ch == 'i') || (ch == 'o') || (ch == 'u')) {
                System.out.println(ch);

            }
        }

    }
}
