import java.util.*;

public class PostfixMachine {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String line = sc.nextLine().trim();

            if (!line.endsWith(";")) {
                System.out.println("ERROR: no END OF STRING in the expression");
                return;
            }

            line = line.substring(0, line.length() - 1).trim(); // remove ';'

            Deque<Integer> stack = new ArrayDeque<>();
            for (String t : line.split("\\s+")) {
                if (t.equals("+") || t.equals("-") || t.equals("*") || t.equals("/")) {
                    int operand2 = stack.pop();   // first popped = operand2
                    int operand1 = stack.pop();   // next popped  = operand1
                    int result;
                    switch (t) {
                        case "+": result = operand1 + operand2; break;
                        case "-": result = operand1 - operand2; break;
                        case "*": result = operand1 * operand2; break;
                        default:  result = operand1 / operand2; break;
                    }
                    stack.push(result);
                } else {
                    stack.push(Integer.parseInt(t));
                }
            }
            System.out.println(stack.pop());
        }
    }  
}       