public class LogicOperator_Prefix_Postfix {
    public static void main(String[] args) {
/*      Toán tử Logic && || !
        && : cổng AND : trả về true khi cả 2 giá trị đều đúng
        || : cổng OR  : trả về true khi 1 trong 2 giá trị đúng
         ! : cổng NOT : đảo ngược - phủ định */
        int i = 11;
        System.out.println(i > 10 && i < 15);
        System.out.println(i > 13 || i < 3);
        System.out.println(!(i > 13 || i < 3));

/*        Prefix_Postfix
        ++ : tăng giá trị lên 1
                syntax: a = 1; a++, ++a => a = 2
                syntax: a = 1; a--, --a => a = 1 */
        int tang = 20;
        int giam = 15;
        System.out.println(tang++);
        System.out.println(giam--);
        System.out.println(++tang);
        System.out.println(--giam);

/*        Lưu ý:
            a++, a-- : postfix
            ++a, --a : prefix
        Ưu tiên:
            Step 1: Prefix
            Step 2: Các phép toán còn lại
            Step 1: Gán giá trị cho biến ở bên trái dấu bằng
            Step 1: Postfix                                   */

        //Example:
        int a = 100;
        int b = 20;
        int c;
        c = a++ - --b + 20 * 10; // tính prefix ở b, tính các phép toán +, *, gán giá trị cho a và b, postfix
        System.out.println(a); // a = 101
        System.out.println(b); // b = 19
        System.out.println(c); // c = 28

    }
}
