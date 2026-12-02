import java.util.*;
import java.util.regex.*;

public class BalanceHTML {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String text = sc.nextLine();

            Pattern tag = Pattern.compile("<\\s*(/?)\\s*([pbiuPBIU])\\s*>");
            Matcher m = tag.matcher(text);

            Deque<Character> stack = new ArrayDeque<>();
            boolean balanced = true;

            while (m.find()) {
                boolean closing = m.group(1).equals("/");
                char name = Character.toLowerCase(m.group(2).charAt(0));
                if (!closing) {
                    stack.push(name);
                } else {
                    if (stack.isEmpty() || stack.pop() != name) {
                        balanced = false;
                        break;
                    }
                }
            }

            if (balanced && stack.isEmpty())
                System.out.println("Balance");
            else
                System.out.println("Not balance");
        }
    }   
}       