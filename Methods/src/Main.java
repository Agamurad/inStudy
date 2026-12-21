import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //İkinci ən böyük element
        int [] arr = {14,2,8,4,23,7,19,3};

        int max = 0;
        int secondMax = 0;

        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                secondMax = max;
                max = arr[i];
            } else if (secondMax < arr[i]) {
                secondMax = arr[i];
            }
        }
        System.out.println("Max: " + max);
        System.out.println("Second Max: " + secondMax);

        //Dublikatları silmək
        int [] secondArr = {1,2,3,3,4,5,5,6,7,7,8};
        int diff = 1;
        for (int i = 1; i < secondArr.length; i++) {
            if (secondArr[i] != secondArr[i-1]) {
                diff++;
            }
        }
        int [] uniqueArr = new int[diff];
        int index = 1;
        for (int i = 1; i < secondArr.length; i++) {
            if (secondArr[i] != secondArr[i-1]) {
                uniqueArr[index] = secondArr[i];
                index++;
            }
        }
        uniqueArr[0] = secondArr[0];
        System.out.println(Arrays.toString(uniqueArr));

        //-------------------------------- Methods --------------------------------
        System.out.println("Toplama: "+ add(5, 2));

        System.out.println("Cüt: " + isEven(12));

        System.out.println("En boyuk eded: " + max(5, 1, 10));

        System.out.println("Faktorial: " + factorial(7));

        //-------------------------------- Strings --------------------------------
        //Böyük hərflə çap
        Scanner sc = new Scanner(System.in);
        System.out.print("Adınızı yazı: ");
        String name = sc.nextLine().toUpperCase(Locale.ROOT);
        System.out.println(name);

        //Simvolun sayı
        String a = "Salam";
        char symbol = 'a';
        int count = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == symbol) {
                count++;
            }
        }
        System.out.println(symbol + " herifi: " + count);

        //İki sözü birləşdirmək
        System.out.print("İlk sözü yaz: ");
        String firstWord = sc.nextLine();
        System.out.print("\nİkinci sözü yaz: ");
        String secondWord = sc.nextLine();
        String resultWord = firstWord + " " + secondWord;
        System.out.println(resultWord);

        //Anagram yoxlaması (biraz kopya çekmişem :/ ) https://www.programiz.com/java-programming/examples/check-if-two-strings-are-anagram
        String firstAnagram = "listen";
        String secondAnagram = "silent";

        if (firstAnagram.length() == secondAnagram.length()) {
            char [] charArr1 = firstAnagram.toCharArray();
            char [] charArr2 = secondAnagram.toCharArray();

            Arrays.sort(charArr1);
            Arrays.sort(charArr2);
            boolean result = false;
            if (Arrays.equals(charArr1, charArr2)) {
                result = true;
            } else {
                result = false;
            }
            System.out.println("Anagram: " + result);
        } else {
            System.out.println("Anagram deyil");
        }

        //Ən uzun söz
        String sentence = "Bu gün hava çox gözəldir";
        String [] sentenceArr = sentence.split(" ");
        String longestWord = sentenceArr[0];
        for (int i = 1; i < sentenceArr.length; i++) {
            if (sentenceArr[i].length() > longestWord.length()) {
                longestWord = sentenceArr[i];
            }
        }
        System.out.println("En uzun söz: " + longestWord);

        //Simvolların tezliyi: https://medium.com/@AlexanderObregon/building-a-character-frequency-counter-in-java-d5949939806d
        String input = "banana";
        int[] counts = new int[128];

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            counts[c]++;
        }

        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                System.out.println((char) i + " -> " + counts[i]);
            }
        }
    }
    //İki ədəd qəbul edib onların cəmini qaytaran add(a, b) metodu yazın.
    static int add (int a, int b) {
        return a+b;
    }
    //Verilmiş ədədin cüt olub-olmadığını yoxlayan və boolean qaytaran isEven(n) metodu yazın.
    static boolean isEven (int n) {
        if (n % 2 == 0 && n != 0) {
            return true;
        } else {
            return false;
        }
    }
    //Üç ədəddən ən böyüyünü qaytaran max(a, b, c) metodu yazın.
    static int max (int a, int b, int c) {
        int max = 0;
        if (a >= b && a >= c) {
            max = a;
        } else if (b >= a && b >= c) {
            max = b;
        } else {
            max = c;
        }
        return max;
    }
    //Faktorial: n ədədinin faktorialını qaytaran factorial(n) metodunu əvvəl dövrlə, sonra rekursiya ilə yazın.
    /*static long factorial(long n) {
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }*/

    // Başa düşmedim aşağıda ki linkden baxdım
    // https://codegym.cc/groups/posts/java-recursion
    static long factorial(long n) {
        if (n != 0) {
            return n * factorial(n-1);
        } else {
            return 1;
        }
    }
}