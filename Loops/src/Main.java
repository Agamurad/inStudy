import java.lang.reflect.Array;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Task 1: 1-dən 20-yə qədər olan bütün ədədləri çap edin
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }

        //Task 2: 1-dən 100-ə qədər olan cüt ədədlərin cəmini tapın və ekrana çıxarın.
        int result = 0;
        for (int i = 2; i <= 100; i+=2) {
            result += i;
        }
        System.out.println("Task2: " + result);

        //Task 2 alternative
        int result2 = 0;
        for (int i = 1; i <= 100; i++) {
            if (i%2 == 0) {
                result2 += i;
            }
        }
        System.out.println("Task2 alternative: " + result2);

        //Task 3:  1-dən 20-ə qədər olan tək ədədlərin hasilini tapın və ekrana çıxarın.
        long task3 = 1;
        for (int i = 1; i <= 20; i++) {
            if (i%2 == 1) {
                task3 *= i;
            }
        }
        System.out.println("Task3: " + task3);

        //Task 4: 10-dan 1-ə qədər ədədləri azalan sırada çap edin.
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        //Task 5: 1-dən 100-ə qədər olan ədədlərin kvadratları cəmini hesablayın
        int task5 = 0;
        for (int i = 1; i <= 100; i++) {
            task5 += i*i;
        }
        System.out.println("Task5: " + task5);

        //Task 6: İstifadəçidən n inputu alınsın və n! hesablansın
        Scanner sc = new Scanner(System.in);
        System.out.print("n ededini daxil et: ");
        int n = sc.nextInt();
        long task6 = 1;
        for (int i = 1; i <= n; i++) {
            task6 *= i;
            //Alternative
            if (i != n) {
                System.out.print(i + "*");
            } else {
                System.out.print(i + " = ");
            }
        }
        System.out.println(n + "! = " + task6);
    }
}