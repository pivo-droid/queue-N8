package structures;

import java.util.Scanner;

// задание 3: командная строка для кольцевого дека, ёмкость 1000
// разбор команд лежит здесь, а сама структура данных в отдельном классе RingDeque
public class Task3DequeCli {

    // выполняет одну команду и возвращает, что надо напечатать
    // null значит, что печатать ничего не нужно
    static String execute(RingDeque deque, String[] parts) {
        // команды регистронезависимы, поэтому приводим к большим буквам
        String command = parts[0].toUpperCase();

        try {
            if (command.equals("ADD_FIRST") || command.equals("ADD_LAST")) {
                if (parts.length != 2) {
                    return "ERROR";
                }
                // если здесь не число, parseInt бросит исключение и мы попадём в catch
                int x = Integer.parseInt(parts[1]);
                if (command.equals("ADD_FIRST")) {
                    deque.addFirst(x);
                } else {
                    deque.addLast(x);
                }
                return null;
            }

            // остальные команды без аргументов
            if (parts.length != 1) {
                return "ERROR";
            }

            if (command.equals("REMOVE_FIRST")) {
                return "" + deque.removeFirst();
            } else if (command.equals("REMOVE_LAST")) {
                return "" + deque.removeLast();
            } else if (command.equals("FIRST")) {
                return "" + deque.getFirst();
            } else if (command.equals("LAST")) {
                return "" + deque.getLast();
            } else if (command.equals("SIZE")) {
                return "" + deque.size();
            } else if (command.equals("EMPTY")) {
                if (deque.isEmpty()) {
                    return "YES";
                }
                return "NO";
            }

            // неизвестная команда
            return "ERROR";
        } catch (NumberFormatException | IllegalStateException e) {
            // не число, переполнение или пустой дек: структура при этом не менялась
            return "ERROR";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RingDeque deque = new RingDeque(1000);

        while (scanner.hasNextLine()) {
            // пробелы по краям строки игнорируем
            String line = scanner.nextLine().trim();
            String[] parts = line.split("\\s+");

            // на EXIT заканчиваем
            if (parts.length == 1 && parts[0].equalsIgnoreCase("EXIT")) {
                break;
            }

            String result = execute(deque, parts);
            if (result != null) {
                System.out.println(result);
            }
        }
    }
}
