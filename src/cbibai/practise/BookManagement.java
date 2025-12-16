package cbibai.practise;

import java.util.Scanner;

public class BookManagement {
    public static void main(String[] args) {
//Khia báo biến toàn cục mảng gồm 100 quyển sách.
        ManaBook[] arrBooks = new ManaBook[100];
        int currentIndex = 0;

        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("***************BOOK MANAGEMENT****************");
            System.out.println("1. Danh sach sach");
            System.out.println("2. Them sach moi");
            System.out.println("3. Cap nhat sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Tim sach theo ten");
            System.out.println("6. Sap xep theo gia tang dan");
            System.out.println("7. Thoat");
            System.out.print("Lua chon cua ban la: ");
            int choise = Integer.parseInt(sc.nextLine());
            switch (choise) {
                case 1:
                    break;
                case 2:
                    ManaBook book1 = new ManaBook();
                    book1.inputData(sc);
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:

                    break;
                case 7:
                    System.exit(0);
                default:
                    System.err.println("Ban da nhap sai moi chon lai");
            }
        } while (true);
    }
}
