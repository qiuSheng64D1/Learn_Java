import java.util.Scanner;

public class Java_Baitap7 {
    public static void main(String[] args) {
        Scanner m = new Scanner(System.in);
        System.out.print("Nhập tháng bất kì: ");
        int thang = m.nextInt();

        if (thang == 4 || thang == 6 || thang == 9 || thang == 11 ){
            System.out.println("Tháng "+thang+" có 30 ngày !!!");
        }
        else if (thang == 2) {
            System.out.print("Hãy nhập năm: ");
            int nam = new Scanner(System.in).nextInt();
            if (nam % 4 == 0 && nam % 100 != 0 || nam % 400 == 0){
                System.out.println("Tháng 2 năm "+nam+" có 29 ngày !!!" );
            } else {
                System.out.println("Tháng 2 năm "+nam+" có 28 ngày !!!");
            }

        } else if ( thang > 12){
            System.out.println("Tháng không hợp lệ !!!");
        }
        else {
            System.out.println("Tháng "+thang+" có 31 ngày !!!");
        }
    }
}
