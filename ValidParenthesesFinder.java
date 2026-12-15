import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParenthesesFinder {

    public static int findMaxValidLength(String input) {
        if (input == null || input.length() < 2) {
            return 0;
        }

        int maxValidLength = 0;
        Deque<Integer> indexStack = new ArrayDeque<>();
        indexStack.push(-1);

        for (int currentIndex = 0; currentIndex < input.length(); currentIndex++) {
            char ch = input.charAt(currentIndex);

            if (ch == '(') {
                indexStack.push(currentIndex);
            } else if (ch == ')') {
                indexStack.pop();

                if (indexStack.isEmpty()) {
                    indexStack.push(currentIndex);
                } else {
                    int currentSpan = currentIndex - indexStack.peek();
                    if (currentSpan > maxValidLength) {
                        maxValidLength = currentSpan;
                    }
                }
            }
        }

        return maxValidLength;
    }

    public static void main(String[] args) {
        String[] testInputs = {"(()", ")()())", "", "((()))", "()(()"};

        for (String test : testInputs) {
            System.out.println("Input: \"" + test + "\" -> Longest Valid Length: " + findMaxValidLength(test));
        }
    }
}