import java.util.Scanner;

public class Main {
    static Shedule shedule = new Shedule();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int command = 0;
            if (scanner.hasNextInt()) {
                command = scanner.nextInt();
            } else {
                System.out.println("Ошибка ввода команды. Введите число.");
                scanner.next();
                continue;
            }
            scanner.nextLine();

            switch (command) {
                case 1:
                    System.out.print("Введите через пробел номер дня недели, номер пары и предмет: ");
                    String addLine = scanner.nextLine();
                    String[] addArray = addLine.split(" ");
                    if (addArray.length < 3) {
                        System.out.println("Недостаточно данных");
                        break;
                    }
                    int dayAdd = 0, slotAdd = 0;
                    boolean valid = true;
                    if (isNumber(addArray[0])) {
                        dayAdd = Integer.parseInt(addArray[0]);
                    } else {
                        System.out.println("Некорректный номер дня");
                        valid = false;
                    }
                    if (valid && isNumber(addArray[1])) {
                        slotAdd = Integer.parseInt(addArray[1]);
                    } else {
                        System.out.println("Некорректный номер слота");
                        valid = false;
                    }
                    if (valid) {
                        shedule.add(dayAdd, slotAdd, addArray[2]);
                    }
                    break;

                case 2:
                    System.out.print("Введите номер дня недели: ");
                    String dayStr = scanner.nextLine();
                    if (isNumber(dayStr)) {
                        shedule.printDay(Integer.parseInt(dayStr));
                    } else {
                        System.out.println("Некорректный номер дня");
                    }
                    break;

                case 3:
                    System.out.print("Введите через пробел номер дня недели и номер слота для удаления: ");
                    String removeLine = scanner.nextLine();
                    String[] removeArray = removeLine.split(" ");
                    if (removeArray.length < 2) {
                        System.out.println("Недостаточно данных");
                        break;
                    }
                    int dayRem = 0, slotRem = 0;
                    boolean validRem = true;
                    if (isNumber(removeArray[0])) {
                        dayRem = Integer.parseInt(removeArray[0]);
                    } else {
                        System.out.println("Некорректный номер дня");
                        validRem = false;
                    }
                    if (validRem && isNumber(removeArray[1])) {
                        slotRem = Integer.parseInt(removeArray[1]);
                    } else {
                        System.out.println("Некорректный номер слота");
                        validRem = false;
                    }
                    if (validRem) {
                        shedule.remove(dayRem, slotRem);
                    }
                    break;

                case 4:
                    shedule.printAll();
                    break;

                case 5:
                    System.out.print("Введите название предмета для поиска: ");
                    String title = scanner.nextLine();
                    shedule.findTitle(title);
                    break;

                default:
                    System.out.println("Неизвестная команда");
            }
            System.out.println();
        }
    }

    public static void printMenu() {
        System.out.println("""
                1) Добавить предмет в расписание
                2) Вывести расписание за день
                3) Удалить предмет из расписания
                4) Вывести расписание на всю неделю
                5) Найти предмет по названию
                """);
        System.out.print("Введите команду: ");
    }

    private static boolean isNumber(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }
}