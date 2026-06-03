import java.util.Scanner;

public class Java_Baitap9 {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        System.out.print("Nhập tháng bất kì: ");
        int thang = A.nextInt();

        if (thang == 1 || thang == 2 || thang == 3){
            System.out.println("Tháng "+thang+" thuộc quí một");
        }
        else if (thang == 4 || thang == 5|| thang == 6) {
            System.out.println("Tháng " + thang + " thuộc quí hai");
        }
        else if (thang == 7 || thang == 8 || thang == 9) {
            System.out.println("Tháng " + thang + " thuộc quí ba");
        }
        else if ( thang > 12 ){
            System.out.println("Tháng không hợp lệ !!!");
        }
        else {
            System.out.println("Tháng " + thang + " thuộc quí bốn");
        }
    }
}
