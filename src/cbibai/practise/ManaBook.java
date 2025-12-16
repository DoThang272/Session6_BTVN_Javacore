package cbibai.practise;

import java.util.Scanner;

public class ManaBook {
    private String bookId;
    private String bookName;
    private float bookPrice;
    private String author;
    private boolean status;

    public ManaBook() {
    }

    public ManaBook(String bookId, String bookName,  float bookPrice, String author, boolean status) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookPrice = bookPrice;
        this.author = author;
        this.status = status;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public float getBookPrice() {
        return bookPrice;
    }

    public void setBookPrice(float bookPrice) {
        this.bookPrice = bookPrice;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void inputData(Scanner sc){
        System.out.println("Moi ban nhap ma sach");
        this.bookId = sc.nextLine();
        System.out.println("Moi ban nhap ten sach");
        this.bookName = sc.nextLine();
        System.out.println("Moi ban nhap gia sach");
        this.bookPrice = Integer.parseInt(sc.nextLine());
        System.out.println("Moi ban nhap ten tac gia");
        this.author = sc.nextLine();
        System.out.println("Moi ban nhap trang thai sach");
        this.status = Boolean.parseBoolean(sc.nextLine());

    }
    public void displayData(){
        System.out.printf("Ma sach: %s - Ten sach: %s - Gia sach: %.2f \n", this.bookId, this.bookName, this.bookPrice);
        System.out.printf("Ten tac gia: %s  -  Trang thai %s\n" , this.author , this.status?"Con hang": "het hang");
    }

}
