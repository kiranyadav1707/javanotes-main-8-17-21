import java.util.Arrays;

public class ArraysDemo {
    public static void main(String[] args) {
        int[] marks = {70, 95, 60, 85};
        System.out.println(marks[0] + " length=" + marks.length);
        Arrays.sort(marks);
        System.out.println(Arrays.toString(marks));
        int[] copy = Arrays.copyOf(marks, 6);          // extra slots filled with 0
        System.out.println(Arrays.toString(copy));
        int[][] table = {{1, 2, 3}, {4, 5, 6}};         // 2 rows, 3 columns
        System.out.println(table[1][2] + " " + Arrays.deepToString(table));
        String[] names = new String[3];                 // default null
        names[0] = "Asha";
        System.out.println(Arrays.toString(names));
    }
}
