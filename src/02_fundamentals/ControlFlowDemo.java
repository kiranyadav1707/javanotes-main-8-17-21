public class ControlFlowDemo {
    public static void main(String[] args) {
        int marks = 76;
        if (marks >= 90) System.out.println("Grade A");
        else if (marks >= 75) System.out.println("Grade B");
        else if (marks >= 50) System.out.println("Grade C");
        else System.out.println("Fail");

        int day = 6;
        switch (day) {                       // old style needs break
            case 6: case 7: System.out.println("Weekend"); break;
            default: System.out.println("Weekday");
        }
        String type = switch (day) { case 6, 7 -> "Weekend"; default -> "Weekday"; };  // new style
        System.out.println(type);
    }
}
