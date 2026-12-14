import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //1. age yaratmaq
        //int age;
        //2. double tipinde price yaratmaq
        //double price;
        //3. boolean tipinde isActive yaratmaq
 /*       boolean isActive;

        age = 20;
        price = 9.99;
        isActive = true;

        char gender = 'k';
        float amount = 4.89f;
        int x;

        System.out.println("age: " + age + "\nprice: " + price + "\nisActive: " + isActive + "\ngender: " + gender + "\namount: " + amount);
*/
        //System.out.println(x);
        //java: variable x might not have been initialized

//        Scanner sc = new Scanner(System.in);
//        int number = sc.nextInt();
//        if (number % 2 == 0 && number != 0) {
//            System.out.println("Cut");
//        } else if(number != 0) {
//            System.out.println("Tek");
//        } else {
//            System.out.println("Eded 0 dir");
//        }

        //Task 1
        {
            Scanner sc = new Scanner(System.in);
            //not: int yazdıqda kiçik ededi böyüye böldükde error yaranır
            System.out.print("İlk ededi daxıl edin: ");
            double firstNumber = sc.nextDouble();
            System.out.print("İkinci ededi daxil edin: ");
            double secondNumber = sc.nextDouble();
            System.out.print("Operatoru daxil edin: (+,-,*,/) ");
            //bele yazanda problem yaranır (string boş olur)
            //String operator = sc.nextLine();
            String operator = sc.next();

            double result = 0;
            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "*":
                    result = firstNumber * secondNumber;
                    break;
                case "/":
                    if (firstNumber != 0 && secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        System.out.println("0 a bolunme olmaz!");
                    }
                    break;
                default:
                    System.out.println("Yanlış emeliyyat düzgün elave et!");
                    break;
            }
            if (result != 0) {
                System.out.println(firstNumber + operator + secondNumber + "=" + result);
            } else {
                System.out.println("Nese sehvlik var düzelt! 404");
            }
        }
        //Task 2
        {
            Scanner sc = new Scanner(System.in);

            System.out.print("Ayın sıra nömresini girin: ");
            int ay = sc.nextInt();

            if (ay <= 12 && ay >= 1) {
                String result = switch (ay) {
                    case 1 -> "Yanvar";
                    case 2 -> "Fevral";
                    case 3 -> "Mart";
                    case 4 -> "Aprel";
                    case 5 -> "May";
                    case 6 -> "İyun";
                    case 7 -> "İyul";
                    case 8 -> "Avqust";
                    case 9 -> "Sentiyabr";
                    case 10 -> "Oktiyabr";
                    case 11 -> "Noyabr";
                    case 12 -> "Dekabr";
                    default -> "Bele bir ay yoxdur!";
                };
                System.out.println(result);

                switch (ay) {
                    case 1,3,5,7,8,10,12:
                        System.out.println(result + " ayı 31 gündür.");
                        break;
                    case 4,6,9,11:
                        System.out.println(result + " ayı 30 gündür.");
                        break;
                    case 2:
                        System.out.println(result + " ayı 28 ve ya 29 gündür.");
                        break;
                    default:
                        System.out.println("Sehv ay nömresi!");
                        break;
                }
                //Task 3
                String fesil = switch (ay) {
                    case 12,1,2 -> "Qış";
                    case 3,4,5 -> "Yaz";
                    case 6,7,8 -> "Yay";
                    case 9,10,11 -> "Payız";
                    default -> "Sehv ay nömresi!";
                };
                System.out.println(result + " ayı " + fesil + " fesilindedir.");
            } else {
                System.out.println("Sehv ay nömresi!");
            }

        }

        //Task 4
        {
            Scanner sc = new Scanner(System.in);
            System.out.print("Herf daxil et: ");
            // sc.nextChar(); deye bir method yoxdur. İlk simvolu götürmek üçün next().charAt(0); kodundan istifade olunur.
            char herf = sc.next().charAt(0);

            String result = switch (herf) {
                case 'a', 'ı', 'o', 'u' -> "Qalin saitdir.";
                case 'e', 'ə', 'i', 'ö', 'ü' -> "İnce saitdir.";
                default -> "Sait deyil!";
            };
            System.out.println(herf + " herfi " + result);
        }

    }
}

