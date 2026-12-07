public class InnerClassDemo {
    private String model = "Swift";
    static class Brand { String name = "Maruti"; }                 // static nested
    class Engine {                                                 // inner class
        void start() { System.out.println(model + " engine started"); }   // uses outer field
    }
    interface Horn { void honk(); }

    public static void main(String[] args) {
        System.out.println(new Brand().name);
        InnerClassDemo car = new InnerClassDemo();
        InnerClassDemo.Engine e = car.new Engine();                // needs outer object
        e.start();

        class Wheel { String info() { return "Local class Wheel"; } }   // local
        System.out.println(new Wheel().info());

        Horn horn = new Horn() { public void honk() { System.out.println("Beep!"); } };  // anonymous
        horn.honk();
        Horn lambdaHorn = () -> System.out.println("Beep via lambda");
        lambdaHorn.honk();
    }
}
