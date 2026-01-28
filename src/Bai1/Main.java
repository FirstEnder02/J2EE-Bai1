package Bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner x = new Scanner(System.in);
        String msg = """
            
            Chương trình quản lý sách
            1. Thêm 1 cuốn sách
            2. Xóa 1 cuốn sách
            3. Thay đổi sách
            4. Xuất thông tin
            5. Tìm sách lập trình
            6. Lấy sách tối đa theo giá
            7. Tìm kiếm theo tác giả
            0. Thoát
            Chọn chức năng:""";

        int chon = -1;
        do {
            System.out.print(msg);
            try {
                chon = Integer.parseInt(x.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số.");
                continue;
            }
            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    newBook.input(listBook);
                    listBook.add(newBook);
                    System.out.println("Thêm sách thành công.");
                }
                case 2 -> {
                    while (true) {
                        System.out.print("Nhập vào mã sách cần xóa (Nhập Enter để xem danh sách):");
                        String input = x.nextLine();
                        if (input.isEmpty()) {
                            if (listBook.isEmpty()) System.out.println("Danh sách trống");
                            else listBook.forEach(Book::output);
                            continue;
                        }
                        try {
                            int bookid = Integer.parseInt(input);
                            Optional<Book> find = listBook.stream().filter(p -> p.getId() == bookid).findFirst();
                            if (find.isPresent()) {
                                System.out.println("Thông tin sách chuẩn bị xóa:");
                                find.get().output();
                                System.out.print("Xác nhận xóa? (Y/N): ");
                                if (x.nextLine().equalsIgnoreCase("Y")) {
                                    listBook.remove(find.get());
                                    System.out.println("Đã xóa sách thành công");
                                } else {
                                    System.out.println("Hủy bỏ xóa.");
                                }
                                break;
                            } else {
                                System.out.println("Mã sách không hợp lệ");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Mã sách không hợp lệ");
                        }
                    }
                }
                case 3 -> {
                    while (true) {
                        System.out.print("Nhập vào mã sách cần điều chỉnh (Nhập Enter để xem danh sách):");
                        String input = x.nextLine();
                        if (input.isEmpty()) {
                            if (listBook.isEmpty()) System.out.println("Danh sách trống");
                            else listBook.forEach(Book::output);
                            continue;
                        }
                        try {
                            int bookid = Integer.parseInt(input);
                            Optional<Book> find = listBook.stream().filter(p -> p.getId() == bookid).findFirst();
                            if (find.isPresent()) {
                                Book b = find.get();
                                System.out.println("Thông tin hiện tại:");
                                b.output();
                                boolean editing = true;
                                while (editing) {
                                    System.out.println("Chọn trường cần sửa: 1.Tên, 2.Tác giả, 3.Giá, 0.Xong");
                                    int field = 0;
                                    try { field = Integer.parseInt(x.nextLine()); } catch (Exception e) {}
                                    switch (field) {
                                        case 1 -> {
                                            System.out.print("Nhập tên mới: ");
                                            b.setTitle(x.nextLine());
                                        }
                                        case 2 -> {
                                            System.out.print("Nhập tác giả mới: ");
                                            b.setAuthor(x.nextLine());
                                        }
                                        case 3 -> {
                                            System.out.print("Nhập giá mới: ");
                                            try { b.setPrice(Long.parseLong(x.nextLine())); } catch (Exception e) {}
                                        }
                                        case 0 -> editing = false;
                                        default -> System.out.println("Lựa chọn không hợp lệ.");
                                    }
                                }
                                System.out.println("Cập nhật thành công.");
                                break;
                            } else {
                                System.out.println("Mã sách không hợp lệ");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Mã sách không hợp lệ");
                        }
                    }
                }
                case 4 -> {
                    if (listBook.isEmpty()) {
                        System.out.println("Danh sách trống");
                    } else {
                        System.out.println("\n Xuất thông tin danh sách ");
                        listBook.forEach(Book::output);
                    }
                }
                case 5 -> {
                    String[] keywords = {"lập trình", "lap trinh", "programming", "code", "coding"};
                    List<Book> filtered = listBook.stream()
                        .filter(b -> {
                            String title = b.getTitle().toLowerCase();
                            for (String kw : keywords) {
                                if (title.contains(kw)) return true;
                            }
                            return false;
                        })
                        .toList();
                    if (filtered.isEmpty()) System.out.println("Không tìm thấy sách nào.");
                    else filtered.forEach(Book::output);
                }
                case 6 -> {
                    System.out.print("Nhập số lượng cuốn sách muốn tìm:");
                    int k = 0;
                    try { k = Integer.parseInt(x.nextLine()); } catch (Exception e) {}
                    System.out.print("Nhập giá sách muốn tìm:");
                    long p = 0;
                    try { p = Long.parseLong(x.nextLine()); } catch (Exception e) {}
                    
                    final long maxPrice = p;
                    listBook.stream()
                        .filter(b -> b.getPrice() < maxPrice)
                        .limit(k)
                        .forEach(Book::output);
                }
                case 7 -> {
                    System.out.print("Nhập tên tác giả muốn tìm:");
                    String authorSearch = x.nextLine().toLowerCase();
                    List<Book> found = listBook.stream()
                        .filter(b -> b.getAuthor().toLowerCase().contains(authorSearch))
                        .toList();
                    if (found.isEmpty()) System.out.println("Không tìm thấy.");
                    else found.forEach(Book::output);
                }
            }
        } while (chon != 0);
    }
}