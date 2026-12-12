package structures;

import java.util.Scanner;

// задание 2: симуляция очереди обслуживания
// ARRIVE id добавляет заявку в хвост, SERVE удаляет из головы и печатает её номер или EMPTY
public class Task2Service {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int q = scanner.nextInt();

        // команд всего q, значит ARRIVE может быть не больше q, и очередь точно не переполнится
        // ёмкость должна быть положительной, поэтому минимум 1
        RequestQueue queue = new RequestQueue(Math.max(q, 1));

        for (int i = 0; i < q; i++) {
            String command = scanner.next();

            if (command.equals("ARRIVE")) {
                queue.enqueue(scanner.nextInt());
            } else if (command.equals("SERVE")) {
                if (queue.isEmpty()) {
                    System.out.println("EMPTY");
                } else {
                    System.out.println(queue.dequeue());
                }
            }
        }
    }
}
