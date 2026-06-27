public class Brackets {
    public static boolean checkBrackets(String str) {

        int balance = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == '(') {
                balance++;
            } else if (str.charAt(i) == ')') {
                balance--;
            }
            if (balance < 0) {
                return false;
            }
        }
        return balance == 0;
    }

    public static void main(String[] args) {

        System.out.println(checkBrackets("()"));
        System.out.println(checkBrackets("(()()((())))"));
        System.out.println(checkBrackets("(((())()"));
    }
}
