import java.util.Scanner;

public class While_java {
    public static void main(String[] args) {
        // Cú pháp của lệnh lập
        // while (điều kiện lặp) {
        //      <khối lệnh lập>
        //}
        int x = 0;
        while (x<=5){
            System.out.println(x);
            x += 1;
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập một số trong khoản 1 đến 99: ");
        int so = sc.nextInt();
        while (so < 1 || so > 99) {
            System.out.println("Vui lòng nhập số trong khoản từ 1 đến 99: ");
            so = sc.nextInt();
            
        }
        System.out.println("Số vừa nhập là: "+so);

    }
}
