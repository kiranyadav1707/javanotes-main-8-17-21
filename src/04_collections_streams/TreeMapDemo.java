import java.util.*;

public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<Integer, String> board = new TreeMap<>();
        board.put(850, "Asha"); board.put(920, "Ravi"); board.put(700, "Meena"); board.put(990, "Zoya");
        System.out.println(board);
        System.out.println(board.firstKey() + " " + board.lastEntry().getValue());
        System.out.println("Below 900: " + board.headMap(900));
        System.out.println("Floor 800: " + board.floorKey(800));
        System.out.println(board.descendingMap());
    }
}
