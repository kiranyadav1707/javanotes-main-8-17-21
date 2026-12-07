import java.io.IOException;
import java.nio.file.*;

public class CheckedVsUncheckedDemo {
    static void readMember(String file) throws IOException {        // declares checked exception
        System.out.println(Files.readString(Path.of(file)));
    }
    public static void main(String[] args) {
        try { readMember("members.txt"); }                          // compiler forces this
        catch (IOException e) { System.out.println("Checked: file problem -> " + e.getClass().getSimpleName()); }

        String[] books = {"Java"};
        try { System.out.println(books[2]); }                       // unchecked: no forcing
        catch (RuntimeException e) { System.out.println("Unchecked: " + e.getClass().getSimpleName()); }
    }
}
