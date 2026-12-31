import java.util.ArrayDeque;
import java.util.Deque;

public class UndoExample {
    private String text = "";
    private final Deque<String> history = new ArrayDeque<>();

    public void type(String addition) {
        history.push(text);
        text += addition;
    }

    public void undo() {
        if (history.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }
        text = history.pop();
    }

    public void print() {
        System.out.println("Text: '" + text + "'");
    }

    public static void main(String[] args) {
        UndoExample editor = new UndoExample();
        editor.type("Hello");
        editor.type(" world");
        editor.type("!");
        editor.print();
        editor.undo();
        editor.print();
        editor.undo();
        editor.print();
    }
}
