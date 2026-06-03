import java.util.Scanner;

public class Java_Baitap13 {
    public static void main(String[] args) {
    /*    Viết chương trình nhập a từ bàn phím
        - Nếu a chẵn, tính tổng các số chẵn từ 0 đến a
        - Nếu a lẽ, in tôi không tính số lẽ và thoát    */
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số nguyên a: ");
        int a = sc.nextInt();
        int tong = 0;
        if (a%2==0){
            for (int i=0; i<=a; i+=2){
                tong += i;
            }
            System.out.println("Tổng các số chẳn từ 0 đến "+a+ " = "+tong);
        }
        else {
            System.out.println("Tôi đéo tính tổng số lẽ oke!!");
        }
    }
}
