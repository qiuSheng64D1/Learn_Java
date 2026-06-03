public class Java_Baitap1 {
    public static void main(String[] args) {
/*  Khai báo biến a = 6
    Thực hiện các phép tính sau và in ra kết quả trên màn hình:
        A) a+=3?
        B) a-=5?
        C) a*=2?
        D) a%=5?
        E) Cho b = 2, rút gọn biểu thức a = a - (b + 7) ?     */

        //Câu A
        int a = 6;
        double cauA = a += 3;

        //Câu B
        a = 6;
        double cauB = a -= 5;

        //Câu C
        a = 6;
        double cauC = a *= 2;

        //Câu D
        a = 6;
        double cauD = a %= 5;

        //Câu E
        a = 6;
        int b = 2;
        double cauE = a -= (b + 7);

        System.out.println("Kết quả câu A: " + cauA);
        System.out.println("Kết quả câu B: " + cauB);
        System.out.println("Kết quả câu C: " + cauC);
        System.out.println("Kết quả câu D: " + cauD);
        System.out.println("Kết quả câu E: " + cauE);

    }
}
