import java.util.Scanner;

public class Java_Baitap6 {
    public static void main(String[] args) {
        // Tính năm nhuần
        System.out.print("Nhập một năm bất kì: ");
        Scanner y = new Scanner(System.in);
        int nam = y.nextInt();
        if (nam % 4 == 0 && nam % 100 != 0 || nam % 400 == 0){
            System.out.println("Năm "+ nam + " là năm nhuận!!!");
        } else {
            System.out.println("Năm "+nam+" không là năm nhuận");
        }
    }
}
