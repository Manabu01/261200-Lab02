//680610784 Poomipat Boonkong
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("unknown", "unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
             this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\n" +
                "Author: " + this.author + "\n" +
                "Price: " + this.price + " ฿\n";

    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
            System.out.println(this.title + " has updated its price!" + "\n");
        }
    }

    public void applyDiscount(double discount) {
        if (discount > 0 && discount < 100) {
            double discountvalue = this.price * (discount / 100);
            this.price = this.price - discountvalue;
            System.out.println(this.title + " has " + discount + "% discount.\n" + this.title + " has updated its price to " + this.price + " ฿\n");
        } else System.out.println(this.title + " tried to apply invalid discount \nDiscount must be in range of 1 to 99" + "\n");
    }
}