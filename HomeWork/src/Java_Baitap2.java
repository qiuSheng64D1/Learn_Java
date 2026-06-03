import java.sql.SQLOutput;
import java.util.Scanner;

public class Java_Baitap2 {
    public static void main(String[] args) {
        /*Nhập bán kính hình tròn:
        a) Tính chu vi hình tròn
        b) Tính diện tích hình tròn   */
        System.out.println("Nhập bán kính hình tròn: ");
        Scanner bankinh = new Scanner(System.in);
        Float r = bankinh.nextFloat();
        double chuvi = 2 *Math.PI* r;
        System.out.println("Chu vi của hình tròn bán kính "+r+" là:"+chuvi);
        double dientich = Math.PI*Math.pow(r,2);
        System.out.println("Diện tích hình tròn bán kính "+r+" là:"+dientich);

    }
}
