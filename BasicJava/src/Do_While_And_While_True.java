public class Do_While_And_While_True {
    public static void main(String[] args) {
        /*     Cú pháp Do While:
        do {
            <khối lệnh lặp>
        }
        while (điều kiện lặp)    */

        // Thực hiện lệnh lặp trước, sau đó nếu đk vẫn đúng thì tiếp tục lặp

        //VÍ dụ tính tổng số từ 1 đến 5
        int x = 0;
        int tong = 0;
        do {
            tong += x;
            System.out.println(tong);
            x++;
            System.out.println(x);
        }
        while (x <=5 );
        System.out.println("Giá trị tổng là: "+tong);

/*
        while true: luôn thực hiện, dùng break để thoát.
*/
        int n =0;
        while (true){
            n++;
            System.out.println("N là: "+n);
            if (n == 100){
                break;
            }
        }
    }
}
