import java.util.Scanner;

public class Java_Baitap14 {
    public static void main(String[] args) {
/*      Viết chương trình tính tổng số lẻ từ 1 đến n
        với n nhập từ bàn phím
        a) Nhập n = 7, tính tổng bỏ qua số 3
        b) Thử break để dừng khi n = 3        */
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số n: ");
        int n = sc.nextInt();
        int kq = 0;
        for (int a=1;a<=n;a+=2){
            kq += a;
        }
        System.out.println("Tổng số lẻ từ 1 đến "+n+" = "+kq);

        // Câu a
        System.out.println("Nhập số n lần nữa: ");
        int n2 = sc.nextInt();
        int kq2 = 0;
        for (int a=1;a<=n2;a+=2){
            if (a==3){
                continue;
            }
            kq2 += a;
        }
        System.out.println("Tổng số lẻ từ 1 đến "+n2+" = "+kq2);


        //Câu b
        System.out.println("Nhập số n nữa đi: ");
        int n3 = sc.nextInt();
        for (int a=1;a<=n3;a+=2){
            System.out.println("Số :"+a);
            if (a==3){
                break;
            }

        }
    }
}
