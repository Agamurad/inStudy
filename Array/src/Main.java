import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1) 10 ölçülü array yarat, elementlərini ekrana çap et.
        int [] arr = new int[] {3,6,7,2,12,23,8,17,9,34};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //2) Arrayin bütün elementlərinin cəmini və ədədi ortasını tap.
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double average = (double) sum / arr.length;
        System.out.println("\nCemi: " + sum);
        System.out.println("Ededi ortası: " + average);

        //3) Arrayin neçə cüt, neçə tək elementi olduğunu tap.
        int even = 0;
        int odd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }
        System.out.println("\nCut: " + even);
        System.out.println("Tek: " + odd);

        //4) Arrayin ən böyük və ən kiçik elementini tap.
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.println("\nMax: " +max);
        System.out.println("Min: " + min);

        //5) Arrayin elementlərini sondan əvvələ doğru çap et.
        for (int i = arr.length-1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        //6) İstifadəçi bir ədəd daxil edir. Bu ədəd arraydadırsa indeksini, yoxdursa "Tapılmadı" yaz.
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEded daxil edin: ");
        int input = sc.nextInt();
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (input == arr[i]) {
                index = i;
            }
        }
        if (index > -1) {
            System.out.println("Index: " + index);
        } else {
            System.out.println("Tapılmadı");
        }

        //--------------------------------------------------------------------------

        //1) Verilmiş array-i artan (ascending) və azalan (descending) qaydada sırala
        System.out.println("--------------------------------------------------");
        Arrays.sort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");

        for (int i = arr.length-1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        //2) İki indeksdəki elementlərin yerini dəyişilməsi(Swap):
        //İstifadəçidən 2 indeks al və həmin indekslərdəki qiymətlərin yerini dəyiş.
        int [] arr2 = {3,6,7,2,12,23,8,17,9,34};
        System.out.print("\nBirinci indexi daxil et: ");
        int index1 = sc.nextInt();

        System.out.print("İkinci indeki daxil et: ");
        int index2 = sc.nextInt();

        int oldArrItem = arr2[index1];
        arr2[index1] = arr2[index2];
        arr2[index2] = oldArrItem;

        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        //3) Array-dən yalnız cüt ədədləri saxla, tək ədədləri sil.
        int count = 0;
        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] % 2 == 0) {
                count++;
            }
        }

        int[] newArr = new int[count];
        int index3 = 0;

        for (int i = 0; i < arr2.length; i++) {
            if (arr2[i] % 2 == 0) {
                newArr[index3] = arr2[i];
                index3++;
            }
        }

        arr2 = newArr;

        System.out.println("Cut ededler: ");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        int a = 5;
        int b = 6;
        int oldA = a;
        a = b;
        b = oldA;
    }
}