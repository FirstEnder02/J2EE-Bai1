import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.text.Normalizer;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.GsonBuilder;

public class Main {
    static List<Book> loadBooks() throws Exception {
        String json = Files.readString(
            Paths.get("db.json"),
            StandardCharsets.UTF_8
        );
        Gson gson = new Gson();
        JsonObject obj = gson.fromJson(json, JsonObject.class);
        Book[] bookArray = gson.fromJson(obj.get("books"), Book[].class);
        return new ArrayList<>(Arrays.asList(bookArray));
    }
    static void saveBooks(List<Book> books) throws Exception {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();
        JsonObject obj = new JsonObject();
        obj.add("books", gson.toJsonTree(books));
        Files.writeString(
            Paths.get("db.json"),
            gson.toJson(obj),
            StandardCharsets.UTF_8
        );
    }
    static String normalize(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim();
    }

    public static void main(String[] args) {
        List<Book> listBook;
        try {
            listBook = loadBooks();
            System.out.println("Hiện tại có " + listBook.size() + " cuốn sách.");
        } catch (Exception e) {
            System.out.println("Không hợp lệ (Không thể tải dữ liệu từ db.json: " + e.getMessage() + ")");
            listBook = new ArrayList<>();
        }

        Scanner x = new Scanner(System.in, StandardCharsets.UTF_8);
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
                System.out.println("Không hợp lệ (Vui lòng nhập số)");
                continue;
            }

            switch (chon) {
                case 1 -> {
                    Book newBook = new Book();
                    while (true) {
                        System.out.print("Nhập mã sách (Nhập Enter để xem danh sách): ");
                        String input = x.nextLine().trim();
                        if (input.isEmpty()) {
                            if (listBook.isEmpty()) {
                                System.out.println("Danh sách trống");
                            } else {
                                listBook.forEach(Book::output);
                            }
                            continue;
                        }
                        try {
                            int newId = Integer.parseInt(input);
                            if (newId < 0) {
                                System.out.println("Không hợp lệ (Mã sách phải lớn hơn hoặc bằng 0)");
                                continue;
                            }
                            if (listBook.stream().anyMatch(b -> b.getId() == newId)) {
                                System.out.println("Không hợp lệ (Mã sách đã tồn tại)");
                                continue;
                            }
                            newBook.setId(newId);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Không hợp lệ (Mã sách không hợp lệ)");
                        }
                    }

                    System.out.print("Nhập tên sách: ");
                    newBook.setTitle(x.nextLine());

                    System.out.print("Nhập Tác giả: ");
                    newBook.setAuthor(x.nextLine());

                    System.out.print("Nhập Đơn giá: ");
                    while (true) {
                        String priceInput = x.nextLine().trim();
                        try {
                            long price = Long.parseLong(priceInput);
                            newBook.setPrice(price);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.print("Không hợp lệ (Giá phải là số nguyên). Nhập lại Đơn giá: ");
                        } catch (IllegalArgumentException e) {
                            System.out.print("Không hợp lệ (" + e.getMessage() + "). Nhập lại Đơn giá: ");
                        }
                    }

                    System.out.println("Thông tin sách đang thêm:");
                    newBook.output();
                    System.out.print("Xác nhận lưu sách mới? (Y/N): ");
                    String conf = x.nextLine().trim();
                    while (true) {
                        if (conf.equalsIgnoreCase("Y") || conf.equalsIgnoreCase("N")) {
                            break;
                        } else {
                            System.out.print("Vui lòng nhập Y hoặc N: ");
                            conf = x.nextLine().trim();
                        }
                    } 
                    if (conf.equalsIgnoreCase("Y")) {
                        listBook.add(newBook);
                        try {
                            saveBooks(listBook);
                            System.out.println("Đã thêm vào db.json.");
                        } catch (Exception e) {
                            System.out.println("Không hợp lệ (Lỗi khi thêm: " + e.getMessage() + ")");
                        }
                    } else if (conf.equalsIgnoreCase("N")) {
                        System.out.println("Hủy thêm sách.");
                    }
                }
                case 2 -> {
                    while (true) {
                        System.out.print("Nhập mã sách cần xóa (Nhấn Enter để xem danh sách; nhập CANCEL để quay về menu): ");
                        String input = x.nextLine().trim();
                        if (input.equalsIgnoreCase("CANCEL")) { break; }
                        if (input.isEmpty()) {
                            if (listBook.isEmpty()) System.out.println("Danh sách trống.");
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
                                while (true) {
                                    String conf = x.nextLine().trim();
                                    if (conf.equalsIgnoreCase("Y")) {
                                        listBook.remove(find.get());
                                        System.out.println("Đã xóa.");
                                        try {
                                            saveBooks(listBook);
                                        } catch (Exception e) {
                                            System.out.println("Không hợp lệ (Lỗi khi lưu: " + e.getMessage() + ")");
                                        }
                                        break;
                                    } else if (conf.equalsIgnoreCase("N")) {
                                        System.out.println("Hủy bỏ xóa.");
                                        break;
                                    } else {
                                        System.out.println("Không hợp lệ (Vui lòng nhập Y hoặc N)");
                                    }
                                }
                                System.out.println("\nDanh sách sách hiện tại:");
                                if (listBook.isEmpty()) System.out.println("Danh sách trống");
                                else listBook.forEach(Book::output);
                                break;
                            } else {
                                System.out.println("Không hợp lệ (Mã sách không hợp lệ)");
                                continue;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Không hợp lệ (Mã sách không hợp lệ)");
                            continue;
                        }
                    }
                }
                case 3 -> {
                    while (true) {
                        System.out.print("Nhập mã sách (Nhấn Enter để xem danh sách; nhập CANCEL để quay về menu): ");
                        String input = x.nextLine().trim();
                        if (input.equalsIgnoreCase("CANCEL")) {
                            System.out.println("Hủy chỉnh sửa, quay về menu.");
                            break;
                        }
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
                                    String fieldInput;
                                    int field = -1;
                                    while (true) {
                                        System.out.println("Chọn trường cần sửa (1.Tên, 2.Tác giả, 3.Giá, 0.Xong):");
                                        fieldInput = x.nextLine().trim();
                                        if (fieldInput.matches("[0-3]")) {
                                            field = Integer.parseInt(fieldInput);
                                            break;
                                        } else {
                                            System.out.println("Không hợp lệ (Vui lòng nhập 1, 2, 3 hoặc 0)");
                                        }
                                    }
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
                                            try {
                                                long newPrice = Long.parseLong(x.nextLine());
                                                b.setPrice(newPrice);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Không hợp lệ (Giá không hợp lệ, phải là số nguyên)");
                                            } catch (IllegalArgumentException e) {
                                                System.out.println("Không hợp lệ (" + e.getMessage() + ")");
                                            }
                                        }
                                        case 0 -> editing = false;
                                    }
                                }
                                System.out.println("Thông tin sách sau khi chỉnh sửa:");
                                b.output();
                                try {
                                    saveBooks(listBook);
                                } catch (Exception e) {
                                    System.out.println("Không hợp lệ (Lỗi khi lưu file: " + e.getMessage() + ")");
                                }
                                break;
                            } else {
                                System.out.println("Không hợp lệ (Mã sách không hợp lệ)");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Không hợp lệ (Mã sách không hợp lệ)");
                        }
                    }
                }

                case 4 -> {
                    if (listBook.isEmpty()) {
                        System.out.println("Danh sách trống");
                    } else {
                        System.out.println("Thông tin danh sách:\n");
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
                    if (filtered.isEmpty()) System.out.println("Không tìm thấy.");
                    else filtered.forEach(Book::output);
                }

                case 6 -> {
                    while (true) {
                        System.out.print("Nhập số lượng cuốn sách (K phải là số nguyên, nhập CANCEL để quay lại): ");
                        String kInput = x.nextLine().trim();
                        if (kInput.equalsIgnoreCase("CANCEL")) break;

                        int k;
                        try {
                            k = Integer.parseInt(kInput);
                            if (k <= 0) {
                                System.out.println("Không hợp lệ (Số lượng phải lớn hơn 0). Nhập lại.");
                                continue;
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Không hợp lệ (Số lượng không hợp lệ). Nhập lại.");
                            continue;
                        }
                        while (true) {
                            System.out.print("Nhập giá cuốn sách (số nguyên, nhập CANCEL để quay lại): ");
                            String pInput = x.nextLine().trim();
                            if (pInput.equalsIgnoreCase("CANCEL")) {
                                break;
                            }

                            long p;
                            try {
                                p = Long.parseLong(pInput);
                                if (p <= 0) {
                                    System.out.println("Không hợp lệ (Giá phải lớn hơn 0). Nhập lại.");
                                    continue;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Không hợp lệ (Giá không hợp lệ). Nhập lại.");
                                continue;
                            }
                            final long maxPrice = p;
                            listBook.stream()
                                    .filter(b -> b.getPrice() < maxPrice)
                                    .limit(k)
                                    .forEach(Book::output);
                            k = -1;
                            break;
                        }
                        if (k == -1) break;
                    }
                }
                case 7 -> {
                    System.out.print("Nhập tên tác giả: ");
                    String authorSearch = x.nextLine().toLowerCase();
                    List<Book> found = listBook.stream()
                            .filter(b -> b.getAuthor().toLowerCase().contains(authorSearch))
                            .toList();
                    if (found.isEmpty()) System.out.println("Không tìm thấy.");
                    else found.forEach(Book::output);
                }
            }

            System.out.println("\n ");
        } while (chon != 0);
    }
}
