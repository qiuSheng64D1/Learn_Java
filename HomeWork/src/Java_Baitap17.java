public class Java_Baitap17 {
    public static void main(String[] args) {
        // Tìm số hoàn hảo từ 1 đến 1000
        // Số hoàn hảo là số có tổng các ước nguyên bằng chính nó (trừ ước bằng nó)
        // Ví dụ 6 = 1 + 2 + 3, tổng các ước 1 2 3 bằng 6
        for (int a=1;a<=1000;a++) {
            int tong = 0;
            for (int i=1;i<a;i++) {
                if (a%i==0) {
                    tong += i;
                }
            }
            if (tong == a) {
                System.out.println("Số " + a + " là số hoàn hảo !!");
            }
        }
    }
}
