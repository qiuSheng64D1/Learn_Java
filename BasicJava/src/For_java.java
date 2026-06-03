public class For_java {
    public static void main(String[] args) {
    /*  DÒng lặp for:
        for ([khởi tạo] ; [điều kiện] ; [bước lặp]){
            <khối lệnh>
        }                                                 */

        // Xuất các số chẵn từ 0 - 10, sau đó tỉnh tổng
        int tong = 0;
        for (int a=0; a<=10 ; a+=2){
            System.out.println("Các số chẵn: "+a);
            tong += a;
        }
        System.out.println("Tổng các số chẵn: "+tong);
    }
}
