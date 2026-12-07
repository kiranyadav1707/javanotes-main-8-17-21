public class InterfaceDemo {
    interface Switchable {
        void on(); void off();
        default void toggle() { System.out.println("toggling..."); on(); }   // default method
        static String info() { return "Switchable v1"; }                      // static method
    }
    interface Dimmable { void dim(int level); }

    static class SmartLight implements Switchable, Dimmable {                 // two interfaces
        public void on() { System.out.println("Light ON"); }
        public void off() { System.out.println("Light OFF"); }
        public void dim(int level) { System.out.println("Dim to " + level + "%"); }
    }
    static class Fan implements Switchable {
        public void on() { System.out.println("Fan ON"); }
        public void off() { System.out.println("Fan OFF"); }
    }
    public static void main(String[] args) {
        SmartLight l = new SmartLight(); l.toggle(); l.dim(40); l.off();
        Switchable f = new Fan(); f.on();
        System.out.println(Switchable.info());
    }
}
