package practice_4;

import java.util.Scanner;

/**
 * 4. Ввод строк до команды "stop" (использовать break)
 * Задача:
 * Программа должна запрашивать строки у пользователя и завершаться только тогда, когда введена команда "stop".
 * Методы и конструкции:
 * Scanner
 * while (true)
 * метод .equals("stop")
 * break
 * System.out.println()
 */
public class breakContinue {
    public static void break1(){
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int n;

        while(true){
            System.out.println("Напиши положительное число для суммирования. " +
                    "А если напишешь отрицательное - программа завершится");
            n = scanner.nextInt();
            if (n >= 0){
                sum += n;
                System.out.println(sum);
            } else {
                System.out.println("Пока!");
                break;
            }
        }
    }

    public static void break2(){
        for (int i = 1; i <= 20; i++){
            if (i % 3 == 0) continue;
            else {
                System.out.println(i);
            }
        }
    }

    public static void break3(){
        Scanner scanner = new Scanner(System.in);

        int num;

        while (true){
            System.out.println("Напиши положительное число и я его выведу на экран. " +
                    "Если напишешь цифру \"0\" - завершу работу");
            num = scanner.nextInt();

            if (num > 0) {
                System.out.println(num);
            } else if (num == 0){
                System.out.println("Пока!");
                break;
            }
        }
    }

    public static void break4(){
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("Введите строку:");

            String str = scanner.next();

            if (str.equals("stop")) {
                break;
            }
        }
    }
}
