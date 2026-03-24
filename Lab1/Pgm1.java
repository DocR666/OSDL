

class Book{
    private int bookId;
    private String title;
    private String author;
    private int price;
    private boolean availability;

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(int price) {
        if (price > 0)
            this.price = price;
        else
            System.out.println("Invalid price.");
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAvailability() {
        return availability;
    }

    

}

public class Pgm1 {
    public static void main(String args[]){
        Book book = new Book();

        book.setBookId(1);
        book.setTitle("1984");
        book.setAuthor("George Orwell");
        book.setPrice(300);
        book.setAvailability(true);

        System.out.println("Book title: "+book.getTitle());
        System.out.println("Author: " +book.getAuthor());
    }
}
