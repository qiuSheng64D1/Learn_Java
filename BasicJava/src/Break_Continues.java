public class Break_Continues {
    public static void main(String[] args) {
    /*    break; dừng vòng lặp
        continue; bỏ qua giá trị trong vòng lặp       */

        // Tính tổng từ 1 đến 5 trừ số 3
        // Continue
        int tong = 0;
        for (int a = 0; a <= 5; a++) {
            if (a == 3) {
                continue; // bỏ qua số 3 đế tính tổng
            }else {
                System.out.println("Số "+a);
                tong += a;
            }
        }
        System.out.println("Tổng các số từ 1 đến 5 không có số 3: " + tong);

        // break
        int i = 0;
        while (i <= 20){
            System.out.println("I đang có giá trị: "+i);
            i++;
            if (i == 15){
                break;
            }
        }

    }
}
