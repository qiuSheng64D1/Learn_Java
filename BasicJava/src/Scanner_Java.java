import java.util.Scanner;

public class Scanner_Java {
    public static void main(String[] args) {
        // Scanner
        // Khai báo cho Scanner
        Scanner A = new Scanner(System.in);

        // Cách 1: Đôi khi nhập liên tiếp chuỗi và số sẽ bị lỗi
        // Nhập chuỗi
        System.out.print("Nhập tên của bạn: ");
        String name = A.nextLine();
        System.out.println("Xin chào "+name);

        // Nhập kiểu số nguyên
        System.out.println("Bạn biết có mấy hành tinh trong hệ mặt trời không ?");
        int count = A.nextInt();
        System.out.println("Bạn thật thông mình, đúng vậy có "+ count +" hành tinh trong hệ mặt trời");

        // Nhập kiểu số thưc
        System.out.println("Vậy bạn biết số pi có giá trị bao nhiêu không ?");
        float pi = A.nextFloat();
        System.out.println("Đúng rồi, số pi bằng :" + pi);

        // Cách 2: khai báo riêng các đối tượng cho mỗi lần nhập
        // Nhập chuỗi
        System.out.println("Nhập tên người yêu của bạn: ");
        String B = new Scanner(System.in).nextLine();
        System.out.println(B+", cô ấy có một cái tên thật đẹp!!!");

        // Nhập số nguyên
        System.out.println("Nhập tên người yêu của bạn: ");
        int month = new Scanner(System.in).nextInt();
        System.out.println("Tháng "+ month +" là cung sư tử rồi !!");

        // float cũng tương tự


    }
}
