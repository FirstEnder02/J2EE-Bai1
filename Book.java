public class Book {
    private int id;
    private String title;
    private String author;
    private long price;

    public Book(int id, String title, String author, long price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Book() {}

    public int getId() { return id; }
    public void setId(int id) { if (id < 0) { throw new IllegalArgumentException("BOOK: Mã số sách phải lớn hơn hoặc bằng 0"); } this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public long getPrice() { return price; }
    public void setPrice(long price) { if (price < 0) { throw new IllegalArgumentException("BOOK: Giá phải lớn hơn hoặc bằng 0"); } this.price = price; }

    @Override
    public String toString() {
        return String.format("Book{id=%d, title='%s', author='%s', price=%d}", id, title, author, price);
    }

    public void output() {
        System.out.println(toString());
    }
}
