import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class DuplicateFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите путь к папке с файлами .txt:");
        String path = scanner.nextLine();

        File directory = new File(path);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Ошибка: Папка не найдена!");
            return;
        }

        Map<String, List<String>> groups = new HashMap<>();

        File[] files = directory.listFiles();

        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(".txt")) {
                    try {
                        String content = new String(Files.readAllBytes(Paths.get(file.getPath())));
                        if (groups.containsKey(content)) {
                            groups.get(content).add(file.getName());
                        } else {
                            List<String> newList = new ArrayList<>();
                            newList.add(file.getName());
                            groups.put(content, newList);
                        }

                    } catch (IOException e) {
                        System.out.println("Не удалось прочитать файл: " + file.getName());
                    }
                }
            }
        }

        System.out.println("\n--- Найденные одинаковые файлы ---");
        boolean found = false;

        for (List<String> group : groups.values()) {
            if (group.size() > 1) {
                found = true;
                System.out.println(String.join(", ", group));
            }
        }

        if (!found) {
            System.out.println("Дубликатов не найдено.");
        }

        scanner.close();
    }
}