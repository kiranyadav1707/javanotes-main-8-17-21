public class ClassLoaderDemo {
    static class SensorDriver { static { System.out.println("SensorDriver loaded and initialised"); } }
    public static void main(String[] args) throws Exception {
        System.out.println("String loader : " + String.class.getClassLoader());       // null = Bootstrap
        ClassLoader app = ClassLoaderDemo.class.getClassLoader();
        System.out.println("My class loader: " + app.getName());
        System.out.println("Parent         : " + app.getParent().getName());
        System.out.println("Before load...");
        Class.forName("ClassLoaderDemo$SensorDriver");                                 // triggers static block
        System.out.println("After load");
    }
}
