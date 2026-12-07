public class StringsDemo {
    public static void main(String[] args) {
        String s = "Java Programming";
        System.out.println(s.length() + " " + s.charAt(0) + " " + s.substring(5) + " " + s.indexOf("Pro"));
        System.out.println(s.toUpperCase() + " | " + s.replace("Java", "Python") + " | " + s);  // s unchanged
        System.out.println("hello".equals("HELLO") + " " + "hello".equalsIgnoreCase("HELLO"));
        String a = new String("x"), b = new String("x");
        System.out.println((a == b) + " " + a.equals(b));         // false true
        for (String w : "a,b,c".split(",")) System.out.print(w + ";");
        System.out.println(String.join("-", "2024", "01", "15") + "  " + "  trim me ".trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) sb.append(i).append(',');
        System.out.println(sb.reverse());
    }
}
