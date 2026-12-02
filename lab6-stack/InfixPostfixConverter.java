import java.util.*;

public class InfixPostfixConverter {

    static int prec(char op) {
        switch (op) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            default: return 0;
        }
    }

    static String toRPN(String expr) {
        expr = expr.replace('-', '-').replace('—', '-'); 
        Deque<Character> ops = new ArrayDeque<>();
        List<String> out = new ArrayList<>();
        int i = 0;
        while (i < expr.length()) {
            char c = expr.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isDigit(c)) {
                int j = i;
                while (j < expr.length() && Character.isDigit(expr.charAt(j))) j++;
                out.add(expr.substring(i, j));      
                i = j;
            } else if (c == '(') {
                ops.push(c);
                i++;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(')
                    out.add(String.valueOf(ops.pop()));
                if (!ops.isEmpty()) ops.pop();       
                i++;
            } else {                                 
                while (!ops.isEmpty() && ops.peek() != '('
                        && prec(ops.peek()) >= prec(c))
                    out.add(String.valueOf(ops.pop()));
                ops.push(c);
                i++;
            }
        }
        while (!ops.isEmpty()) out.add(String.valueOf(ops.pop()));
        return String.join(" ", out);
    }

   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println(toRPN(sc.nextLine()));
    sc.close();
    }
}
