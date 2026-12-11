public class Main {
    public static void main(String[] args) {
        Book wannakkadeelumnum = new Book("Wannakkadee Lumnum","Soonthorn Pol" , 150);
        System.out.println(wannakkadeelumnum.getDetails());
        wannakkadeelumnum.updatePrice(2000);
        System.out.println(wannakkadeelumnum.getDetails());

        Book blank = new Book();
        System.out.println(blank.getDetails());

        Book hp1Book = new Book("Harry Potter and the Philosopher\'s Stone", "J.K. Rowling", 350.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.updatePrice(32000.00);
        System.out.println(hp1Book.getDetails());

        hp1Book.applyDiscount(-60.5);
        System.out.println(hp1Book.getDetails());

        wannakkadeelumnum.applyDiscount(70);
        System.out.println(wannakkadeelumnum.getDetails());
    }
}