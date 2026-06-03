public class Variable {
    public static void main(String[] args) {
        // Biến là vùng nhớ
        // Variable has two values: can change value and can't change value (const)

        // Khai báo biến
        int bien1;
        bien1 = 0;
        System.out.println("Biến 1 lúc đầu: "+bien1);
        bien1 = 1;

        // Khởi tạo biến
        int bien2 = 2;
        float bienfloat = 11.08f ; //Kiểu float cần thêm "f" ở cuối
        double biendouble = 18.03;

        // Khai báo nhiều biến cùng kiểu dữ liệu
        int bien3, bien4, bien5;
        bien3 = 3;
        bien4 = 4;
        bien5 = 5;

        // thêm final để tạo biến hằng số
        final int BIEN6;
        final int BIEN7 = 7;
        BIEN6 = 6;
        System.out.println("Biến 1 lúc sau: "+ bien1);
        System.out.println("Biến 2: "+ bien2);
        System.out.println("Biến 3: "+ bien3);
        System.out.println("Biến Float: "+ bienfloat);
        System.out.println("Biến Double: "+ biendouble);
        System.out.println("Biến 4: "+ bien4);
        System.out.println("Biến 5: "+ bien5);
        System.out.println("Biến 6: "+ BIEN6);
        System.out.println("Biến 7: "+ BIEN7);

        //Quy tắt khai báo biến
        System.out.println("Tên biến chỉ chứa các ký tự: a-z, A-Z, 0-9, dấu _, dấu $\n");
        int Tuu_1803$ = 21;
        System.out.println("Tuổi của Thịnh là "+ Tuu_1803$ +" tuổi\n");

        System.out.println("Tên biến không bắt đầu bằng số\n");
        //int 0s = 10; // --> Lỗi

        System.out.println("Tên biến không trùng với từ khóa / từ dành riêng cho Java \n");
        //int long = 22; // --> Lỗi

        System.out.println("Tên biến phân biệt hoa với thường\n");


        System.out.println("Tên biến tuân theo quy tắt camelCase: Lạc đà\n");
        System.out.println("Chữ thứ 2 trong tên biến trở đi viết hoa\n");
        int tuoiQuocThinh = 21;
        int tuoiquocthinh = 21;
        System.out.println("Tuổi của thịnh:"+tuoiQuocThinh+"tuổi\n");
        System.out.println("Tuổi của thịnh:"+tuoiquocthinh+"tuổi");
        //đều được nhưng nên đặt theo camelCase tránh nhầm lẫn

    }
}
