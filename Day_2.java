public class Day_2 {
    public static void main(String[] args) {
        int num1 = 267;
        int num2 = -154;
        int num3 = 197;
        int num4 = 5;

        System.out.println( "Even");
        if (Math.abs(num1 % 2) == 0) {
            System.out.println("2");
        } else {
            System.out.println("1");
        }

        System.out.println(" Odd");
        if (Math.abs(num1 % 2) == 1) {
            System.out.println("2");
        } else {
            System.out.println("1");
        }

        System.out.println("Last Digit Test");
        System.out.println(Math.abs(num3 % 10));
        System.out.println(Math.abs(-num3 % 10));

        System.out.println("Second Last Digit Test");
        int temp = Math.abs(num3);
        if (temp < 10) {
            System.out.println("-1");
        } else {
            System.out.println((temp / 10) % 10);
        }

        System.out.println("Sum of Last Digits Test");
        int lastDigit1 = Math.abs(num1 % 10);
        int lastDigit2 = Math.abs(num2 % 10);
        System.out.println(lastDigit1 + lastDigit2);
    }
}
