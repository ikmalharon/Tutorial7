import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class StackAndQueue {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLine()) {
            return;
        }

        int t = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = scanner.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (int j = 0; j < line.length(); j++) {
                char ch = line.charAt(j);

                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*') {
                    if (!stack.isEmpty()) {
                        queue.add(stack.pop());
                    }
                }
            }

            StringBuilder stackOut = new StringBuilder("[ ");
            while (!stack.isEmpty()) {
                stackOut.append(stack.pop()).append(" ");
            }
            stackOut.append("]");

            StringBuilder queueOut = new StringBuilder("[ ");
            while (!queue.isEmpty()) {
                queueOut.append(queue.remove()).append(" ");
            }
            queueOut.append("]");

            System.out.println(stackOut.toString() + " " + queueOut.toString());
        }
    }
}
