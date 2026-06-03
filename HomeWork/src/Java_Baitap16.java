public class Java_Baitap16 {
    public static void main(String[] args) {
    // Viết chương trình tính tổng S = 1! + 2! + 3! ....10!
        int s=0;
        for (int n=1;n<=10;n++) {
            int kq=1;
            for (int a = 1; a <= n; a++) {
                kq *= a;
            }
            System.out.println(kq);
            s += kq;
        }
        System.out.println("Tổng các giai thừa từ 1 đến 10: "+s);
    }
}
