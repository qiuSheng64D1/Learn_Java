public class CastingType {
    public static void main(String[] args) {
        System.out.println("Tại sao phải ép kiểu");
        // Trong quá trình tính toán có thể kiểu dữ liệu bị thay đổi
        //Example
        int a = 10;
        int b = 15;
        double kq1 = a / b;
        System.out.println(kq1); //kết quả sẽ xuất số nguyên vì int / int = 0.0
        double kq2 = (double) a/b;
        System.out.println(kq2); //kết quả sẽ xuất số thực = 0.667

        //Có 2 dạng Casting:
        // Ép kiểu rộng : bé > lớn : không lo mất dữ liệu
        // int > long > float > double
        int value1 = 5;
        int value2 = 10;
        double result = (double) value1/value2 ;
        System.out.println(result);

        // Ép kiểu hẹp: lớn > bé : có khả năng mất dữ liệu
        // double > float > long > int
        int gt1 = 128;
        byte gt2 = (byte) gt1;
        System.out.println(gt1); //giá trị = 128
        System.out.println(gt2); //giá trị = -128, quá arrange của byte (-128 >> 127)
    }
}
