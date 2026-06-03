public class Operator {
    public static void main(String[] args) {
        // TOán gán
        System.out.println("Toán tử gán cộng");
        int x = 20;
        x += 10; //x = x + 10
        System.out.println(x);

        int x1 = 20;
        x1 -= 10; //x = x - 10
        System.out.println(x1);

        int x2 = 20;
        x2 *= 10; //x = x * 10
        System.out.println(x2);

        int x3 = 20;
        x3 /= 10; //x = x / 10
        System.out.println(x3);

        int x4 = 20;
        double kq = x4 %= 11.2; //kq = x % 11.2 (dư 8.8)
        System.out.println(x4);

        //Toán tử so sánh
        System.out.println("Toán tử so sánh");
        int a = 4;
        int b = 10;
        System.out.println(a == b); // bằng nhau
        System.out.println(a != b); // khác nhau
        System.out.println(a > b); // lớn hơn
        System.out.println(a < b); // bé hơn
        System.out.println(a >= b); // lớn hơn hoặc bằng
        System.out.println(a <= b); // bé hơn hoặc bằng

    }
}
