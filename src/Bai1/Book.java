package Bai1;

import java.util.Scanner;
import java.util.List;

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
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }

    

    public void input(List<Book> existingBooks) {
        Scanner x = new Scanner(System.in);
        while (true) {
            System.out.print("Nhập mã sách (Nhập Enter để xem danh sách):");
            String input = x.nextLine();
            if (input.isEmpty()) {
                if (existingBooks.isEmpty()) {
                    System.out.println("Danh sách trống");
                } else {
                    System.out.println("\n--- Danh sách hiện tại ---");
                    existingBooks.forEach(Book::output);
                    System.out.println("--------------------------");
                }
                continue;
            }
            try {
                int newId = Integer.parseInt(input);
                if (existingBooks.stream().anyMatch(b -> b.getId() == newId)) {
                    System.out.println("Mã sách đã tồn tại. Vui lòng nhập mã khác.");
                    continue;
                }
                this.id = newId;
                break;
            } catch (NumberFormatException e) {
                System.out.println("Mã sách không hợp lệ (phải là số).");
            }
        }
        System.out.print("Nhập tên sách:");
        this.title = x.nextLine();
        System.out.print("Nhập Tác giả:");
        this.author = x.nextLine();
        System.out.print("Nhập Đơn giá:");
        while (true) {
            try {
                this.price = Long.parseLong(x.nextLine());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Giá không hợp lệ. Nhập lại Đơn giá:");
            }
        }
    }

    public void output() {
        String msg = """
            BOOK: id=%d, title=%s, author=%s, price=%d""".formatted(id, title, author, price);
        System.out.println(msg);
    }
}