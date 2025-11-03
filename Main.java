public class Main {

    public static String cleanText(String text) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            if (Character.isLetterOrDigit(c)) {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static boolean isPalindrome(String text) {
        String cleaned = cleanText(text);
        MyStack stack = new MyStack(cleaned.length());

        for (int i = 0; i < cleaned.length(); i++) {
            stack.push(cleaned.charAt(i));
        }

        for (int i = 0; i < cleaned.length(); i++) {
            if (cleaned.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String text1 = "Anita lava la tina";
        String text2 = "Hola";

        System.out.println("\"" + text1 + "\" → " + isPalindrome(text1));
        System.out.println("\"" + text2 + "\" → " + isPalindrome(text2));
    }
}
