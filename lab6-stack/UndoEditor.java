import java.util.*;

public class UndoEditor {
    private Deque<String> textStack;   
    private Deque<String> undoStack;   

    public UndoEditor() {
        textStack = new ArrayDeque<>();
        undoStack = new ArrayDeque<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

   
    public String undo() {
        if (textStack.isEmpty()) return null;
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(join(undoStack));
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(join(textStack));
    }

    
    private String join(Deque<String> d) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = d.descendingIterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(" ");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            UndoEditor editor = new UndoEditor();

            while (sc.hasNextLine()) {
                String word = sc.nextLine().trim();
                if (word.equals("EXIT")) break;
                if (word.equalsIgnoreCase("undo")) {
                    if (editor.undo() == null)
                        System.out.println("Nothing to undo.");
                } else {
                    editor.addText(word);
                }
            }
            editor.displayFinalSentence();
            editor.displayUndoHistory();
        }
    }   
}       