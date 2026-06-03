import java.util.Scanner;

public class Java_Baitap4 {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        System.out.print("Nhập tổng của 2 số: ");
        float tong = A.nextFloat();
        System.out.print("Nhập hiệu của 2 số: ");
        float hieu = A.nextFloat();

        float x;
        float y;
        int z = 1;
        if (z == 1){
            x = (tong + hieu) / 2;
            y = x - hieu;
            System.out.println("Giá trị x là: "+ x);
            System.out.print("Giá trị y là: "+ y);
        }
    }
}
