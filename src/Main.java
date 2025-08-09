import java.util.ArrayList;
import java.util.Scanner;

import static java.lang.System.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(in);
        ArrayList<String> list = new ArrayList<String>();

        boolean start = true;


        while (start) {

            System.out.println("Добавить заметку");
            System.out.println("Проверить заметки");
            System.out.println("Выйти");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:

                    while (true) {

                            System.out.println("Например: Приготовить поесть");
                            String var = sc.nextLine();
                             System.out.println("Добавлена новая заметка:" + var);
                            list.add(var);

                            System.out.println("Вернуться в меню выбора (y/n)");
                            String answer = sc.nextLine();

                            if (answer.equals("y")) {
                                break;
                            }
                    }

                break;
                case 2:

                        if (list.isEmpty()) {
                            System.out.println("Список задач пуст");
                        } else {
                        System.out.println("Список задач:" + list);
                }

                    case 3:

                        System.out.println("Вы уверенны что хотите выйти? (y/n)");
                        String answer = sc.nextLine();

                        if  (answer.equals("y")) {
                             start = false;
                            System.out.println("Выход с программы");
                        } else if (answer.equals("n")) {
                            System.out.println("Отмена выхода.");
                        } else {
                             System.out.println("Выберите y или n");
                        }

                        break;

                    default:
                        System.out.println("Введите правильное значение");

                        break;
            }

        }
        sc.close();
    }
}