import java.util.*;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> undo = new Stack<>();
        undo.push("add Phone"); undo.push("add Case"); undo.push("remove Phone");
        System.out.println(undo + " top=" + undo.peek());
        System.out.println("Undo: " + undo.pop());
        System.out.println(undo.search("add Phone") + " empty? " + undo.empty());
        undo.clear();
        try { undo.pop(); } catch (EmptyStackException e) { System.out.println("Nothing to undo"); }
    }
}
