import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      PersonManage pm = new PersonManage();
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("MENU QUẢN LÝ NGƯỜI DÙNG ***************\n" +
                    "\n" +
                    "1. Thêm người dùng\n" +
                    "\n" +
                    "2. Xóa người dùng\n" +
                    "\n" +
                    "3. Hiển thị danh sách người dùng\n" +
                    "\n" +
                    "4. Thoát\n" +
                    "\n" +
                    "Lựa chọn của bạn: Lựa chọn của bạn:");
            int choi = Integer.parseInt(sc.nextLine());
            switch (choi){
                case 1:
                    System.out.println("Nhap ten");
                    String name = sc.nextLine();
                    System.out.println("Nhap sdt");
                    String phone = sc.nextLine();
                    System.out.println("Nhap mail");
                    String mail = sc.nextLine();
                    pm.addPerson(new Person(name,phone,mail));break;
                case 2:
                    System.out.println("Nhap mail");
                    String mail1 = sc.nextLine();
                    pm.dele(mail1);break;
                case 3:
                    pm.display();break;
                case 4:return;
                default:
                    System.out.println("Moi ban chon lai");
            }
        }
    }
}