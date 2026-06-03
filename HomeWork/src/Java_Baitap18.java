import java.util.Scanner;
public class Java_Baitap18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String b = "yes";

        while (b=="yes") {
            System.out.print("Nhập số nguyên a: ");
            int a = sc.nextInt();

            int count = 0;
            for (int i = 1; i <= a; i++) {
                if (a % i == 0) {
                    count++;
                }
            }

            if (count == 2) { // chỉ chia hết cho 1 và chính nó
                System.out.println(a + " là số nguyên tố !!!");
            } else {
                System.out.println(a + " không là số nguyên tố !!!");
            }

            sc.nextLine(); // bỏ ký tự xuống dòng còn lại
            System.out.print("Bạn có muốn tiếp tục chương trình không? (yes/no): ");
            b = sc.nextLine();
        }
        System.out.println("Chương trình đã kết thúc. Cảm ơn bạn!");
    }
}
