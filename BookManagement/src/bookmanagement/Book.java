
package bookmanagement;


public class Book {
    private String ID;
    private String name;
    private String publisher;
    private String author;
    private String category;
    private int year;
    private double price;
    public Book(){
        
    }

    public Book(String ID, String name, String publisher, String author, String category, int year, double price) {
        this.ID = ID;
        this.name = name;
        this.publisher = publisher;
        this.author = author;
        this.category = category;
        this.year = year;
        this.price = price;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    

    
    
}
