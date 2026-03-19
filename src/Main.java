import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MobileManager manager = new MobileManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU QUAN LY DIEN THOAI ---");
            System.out.println("1. Them moi\n2. Xoa\n3. Xem danh sach\n4. Tim kiem\n5. Thoat");
            System.out.print("Chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            try {
                switch (choice) {
                    case 1:
                        addNewMobile(manager, sc);
                        break;
                    case 2:
                        System.out.print("Nhap ID can xoa: ");
                        manager.deleteMobile(Integer.parseInt(sc.nextLine()));
                        break;
                    case 3:
                        manager.displayAll();
                        break;
                    case 4:
                        System.out.print("Nhap tu khoa tim kiem: ");
                        manager.search(sc.nextLine());
                        break;
                    case 5:
                        System.exit(0);
                }
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }

    private static void addNewMobile(MobileManager manager, Scanner sc) {
        System.out.print("1. Chinh hang / 2. Xach tay: ");
        int type = Integer.parseInt(sc.nextLine());

        System.out.print("Ten: "); String name = sc.nextLine();
        System.out.print("Gia (>0): "); double price = Double.parseDouble(sc.nextLine());
        if (price <= 0) throw new RuntimeException("Gia phai duong!");

        System.out.print("So luong (>0): "); int qty = Integer.parseInt(sc.nextLine());
        System.out.print("Nha san xuat: "); String nsx = sc.nextLine();

        if (type == 1) {
            System.out.print("TG bao hanh (1-730 ngay): "); int time = Integer.parseInt(sc.nextLine());
            if (time <= 0 || time > 730) throw new RuntimeException("TG bao hanh khong hop le!");
            System.out.print("Pham vi (Toan Quoc/Quoc Te): "); String scope = sc.nextLine();
            manager.addMobile(new AuthenticMobile(manager.getNextId(), name, price, qty, nsx, time, scope));
        } else {
            System.out.print("Quoc gia (khong duoc la Viet Nam): "); String country = sc.nextLine();
            if (country.equalsIgnoreCase("Viet Nam")) throw new RuntimeException("Quoc gia khong hop le!");
            System.out.print("Trang thai (Da sua chua/Chua sua chua): "); String status = sc.nextLine();
            manager.addMobile(new HandcarriedMobile(manager.getNextId(), name, price, qty, nsx, country, status));
        }
        System.out.println("Them thanh cong!");
    }
}