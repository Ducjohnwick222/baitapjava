import java.util.ArrayList;
import java.util.List;

interface Item {
    void displayInfo();
}

class Book implements Item {
    private String title;
    private String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayInfo() {
        System.out.println("Sách: " + title + " - Tác giả: " + author);
    }
}

class Phone implements Item {
    private String brand;
    private String model;

    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void displayInfo() {
        System.out.println("Điện thoại: " + brand + " " + model);
    }
}

class Food implements Item {
    private String name;
    private String expiryDate;

    public Food(String name, String expiryDate) {
        this.name = name;
        this.expiryDate = expiryDate;
    }

    public void displayInfo() {
        System.out.println("Thực phẩm: " + name + " - HSD: " + expiryDate);
    }
}

class Block<T extends Item> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
    }

    public void removeItem(T item) {
        items.remove(item);
    }

    public void displayItems() {
        for (T item : items) {
            item.displayInfo();
        }
    }
}

public class baitap {
    public static void main(String[] args) {
        Block<Book> bookBlock = new Block<>();
        bookBlock.addItem(new Book("Lập trình Java", "Nguyễn Văn A"));
        bookBlock.addItem(new Book("OOP cơ bản", "Trần Văn B"));

        Block<Phone> phoneBlock = new Block<>();
        phoneBlock.addItem(new Phone("Apple", "iPhone 15"));
        phoneBlock.addItem(new Phone("Samsung", "S24 Ultra"));

        Block<Food> foodBlock = new Block<>();
        foodBlock.addItem(new Food("Bánh mì", "12/11/2025"));
        foodBlock.addItem(new Food("Sữa tươi", "15/11/2025"));

        System.out.println("=== Danh sách Sách ===");
        bookBlock.displayItems();

        System.out.println("\n=== Danh sách Điện thoại ===");
        phoneBlock.displayItems();

        System.out.println("\n=== Danh sách Thực phẩm ===");
        foodBlock.displayItems();
    }
}
