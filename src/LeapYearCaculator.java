import java.util.Scanner;

public class LeapYearCaculator {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("nhap vao mot nam ");
        int year = scanner.nextInt();

        boolean isLeapYear = false;

        boolean isDivisibleBy4 = (year % 4 == 0);
        boolean isDivisibleBy100 = (year % 100 == 0);
        boolean isDivisibleBy400 = (year % 400 == 0);

        if (isDivisibleBy4) {
            if (isDivisibleBy100) {
                if (isDivisibleBy400) {
                    isLeapYear = true;
                }
            } else {
                isLeapYear = true;
            }
        }
        if (isLeapYear) {
            System.out.printf("%d la nam nhuan", year);

        } else {
            System.out.printf("%d khong phai nam nhuan", year);
        }
        scanner.close();

    }
}
