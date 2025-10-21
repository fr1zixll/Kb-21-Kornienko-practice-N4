package org.college.ap.practice4;
        import java.util.Scanner;
    public class Main{
        public static void main(String[]args){
//           // 1 вариант задание 1
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Enter value x (Не обязательно с плавающей точкой (through , ))");
//        double x = scanner.nextDouble();
//
//        System.out.println("Enter value a (Не обязательно с плавающей точкой (through , ))");
//        double a = scanner.nextDouble();
//
//        System.out.println("enter value b (Не обязательно с плавающей точкой (through , ))");
//        double b = scanner.nextDouble();
//
//            double f;
//
//         switch ((int) x){
//             case 1:
//             case 2:
//                 f = 9;
//                 System.out.println("f(x)= " +f);
//                 break;
//             case 3:
//                 f = (a * x) / (a * x * x + x + b);
//                 System.out.println("f(x)= " +f);
//
//         }

            //Задание 2 Вариант 2:

//            Scanner scanner = new Scanner(System.in);
//            String str = "";
//            int count = 0;
//            char chr;
//            int i = 0;
//
//            System.out.println("Введите свой текст (В одну строку): ");
//            str = scanner.nextLine();
//
//            while (i < str.length()) {
//                chr = str.charAt(i);
//                if (chr == '.' || chr == '?' || chr == '!'){ count++;
//
//                }
//                i++;
//            }
//            System.out.println("Количество предложений:"+ count);
//

            //Задание 3 Вариант 2:

            Scanner scanner = new Scanner(System.in);
            System.out.println("Введи число N:");
            int N = scanner.nextInt();

            System.out.println("Простые числа от 1 до " +N);
            //outerLoop:

            for (int i= 2; i <=N; i++) {
                int count = 0;

              // innerLoop:
                for (int j = 1; j <= i; j++) {
                    if (i % j == 0)
                        count++;
                if (count == 2)
                System.out.print(i + " ");

            }
         }
         scanner.close();
        }
    }
// незнаю последнее выводит неправильно