
package exception;

public class TryCatchTest {

    public static void main(String[] args) {

        System.out.println("===== 프로그램 시작 =====");

        arthmenticException();
        indexException();
        nullPointerException();
        numberFormatException();
        System.out.println("===== 프로그램 종료 =====");
    }

    public static void arthmenticException() {
        int a = 10, b = 0;

        try {
            int c = a / b;
        } catch (ArithmeticException e) {
            e.printStackTrace();
            System.out.println(e.toString());
            System.out.println(e.getMessage());
        }
    }

    public static void indexException() {
        int[] array = {0, 1, 2};

        try {
            System.out.println(array[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("배열 인덱스 범위 초과!");
        }
    }

    public static void nullPointerException() {
        String str = null;

        try {
            str.charAt(1);
        } catch (NullPointerException e) {
            System.out.println("객체가 null입니다.");
        }
    }

    public static void numberFormatException() {
        String str = "123AA";

        try {
            int num = Integer.parseInt(str);
        } catch (NumberFormatException e) {
            System.out.println("숫자로 변환할 수 없습니다.");
        }
    }
}
