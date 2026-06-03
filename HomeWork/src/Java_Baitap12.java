import java.util.Scanner;

public class Java_Baitap12 {
    public static void main(String[] args) {
    /*    Viết chương trình nhập số nguyên n, in ra kết quả n!     */
        Scanner sc = new Scanner(System.in);
        // Dùng FOR
        System.out.print("Nhập số nguyên n: ");
        int n = sc.nextInt();
        int kq = 1;
        for (int a=1; a<=n; a++){
            kq *= a;
        }
        System.out.println("Giai thừa của "+n+" là: "+kq);

        // Dùng While
        System.out.print("Nhập số nguyên n: ");
        int kq2 = 1;
        int n2 = sc.nextInt();
        int a = 1;
        while (n2 > 0){
            kq2 *= a;
            a++;
            if (a==n2){
                kq2 *= n2;
                break;
            }
        }
        System.out.println("Giai thừa của "+n2+" là: "+kq2);
    }
}
