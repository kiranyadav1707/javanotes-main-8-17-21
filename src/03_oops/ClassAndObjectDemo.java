public class ClassAndObjectDemo {
    static class Book {
        String title; String author; int pages;
        void show() { System.out.println(title + " by " + author + " (" + pages + " pages)"); }
    }
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Java Basics"; b1.author = "Rao"; b1.pages = 300;
        Book b2 = new Book();
        b2.title = "OOP Guide"; b2.author = "Devi"; b2.pages = 250;
        b1.show(); b2.show();
        Book alias = b1;                 // same object, two names
        alias.title = "Java Basics 2nd Ed";
        b1.show();                       // shows the changed title
    }
}
