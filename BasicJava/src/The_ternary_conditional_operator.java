import java.util.Scanner;

public class The_ternary_conditional_operator {
    public static void main(String[] args) {
        //Toán tử 3 ngôi
        //Cú pháp:
        // bien = bieu thuc 1 ? bieu thuc 2 : bieu thuc 3;
        // - nhập biến: kiểm tra điều kiện ở biểu thức 1
        // - nếu đúng thực hiện biểu thức sai và ngược lại
        // - sau đó trả về giá trị biến
        Scanner a = new Scanner(System.in);
        System.out.print("Nhập số bất kì: ");
        int bien = a.nextInt();
        String kq = (bien % 2 == 0) ? "Chẳn" : "Lẻ";
        System.out.println(kq);
    }
}
