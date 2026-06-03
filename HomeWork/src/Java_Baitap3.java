import java.util.Scanner;

public class Java_Baitap3 {
    public static void main(String[] args) {
        System.out.println("Tinh chu vi và diện tích hình chữ nhật");
        Scanner a = new Scanner(System.in);

        System.out.print("Nhập chiều dài:");
        float dai = a.nextFloat();
        System.out.print("Nhập chiều rộng: ");
        float rong = a.nextFloat();
        double chuvi = (dai+rong)*2;
        System.out.println("Chu vi hình chữ nhật là:"+chuvi);
        double dientich = dai*rong;
        System.out.println("Diện tích hình chữ nhật là:"+dientich);


    }
}
