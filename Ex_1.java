package HomeWork;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Ex_1 {
    public static void main(String[] args) {
        File gamesDir = new File("src/HomeWork/Games"); // Для Windows

        StringBuilder log = new StringBuilder();

        // 1. Создаём основные каталоги
        createDirectory(gamesDir, "src", log);
        createDirectory(gamesDir, "res", log);
        createDirectory(gamesDir, "savegames", log);
        createDirectory(gamesDir, "temp", log);

        // 2. Каталоги внутри src
        File srcDir = new File(gamesDir, "src");
        createDirectory(srcDir, "main", log);
        createDirectory(srcDir, "test", log);

        // 3. Файлы в main
        File mainDir = new File(srcDir, "main");
        createFile(mainDir, "Main.java", log);
        createFile(mainDir, "Utils.java", log);

        // 4. Каталоги в res
        File resDir = new File(gamesDir, "res");
        createDirectory(resDir, "drawables", log);
        createDirectory(resDir, "vectors", log);
        createDirectory(resDir, "icons", log);

        // 5. Файл temp.txt
        File tempDir = new File(gamesDir, "temp");
        createFile(tempDir, "temp.txt", log);

        // Записываем лог в temp.txt
        writeLogToFile(tempDir, "temp.txt", log.toString());
    }

    private static void createDirectory(File parent, String dirName, StringBuilder log) {
        File dir = new File(parent, dirName);
        String path = dir.getAbsolutePath();

        if (dir.exists()) {
            log.append("[INFO] Каталог уже существует: ").append(path).append("\n");
            return;
        }

        if (dir.mkdir()) {
            log.append("[OK] Создан каталог: ").append(path).append("\n");
        } else {
            log.append("[ERROR] Не удалось создать каталог: ").append(path).append("\n");
            log.append("       Родительский каталог существует: ").append(parent.exists()).append("\n");
            log.append("       Права на запись: ").append(parent.canWrite()).append("\n");
        }
    }

    private static void createFile(File parent, String fileName, StringBuilder log) {
        File file = new File(parent, fileName);
        String path = file.getAbsolutePath();

        if (file.exists()) {
            log.append("[INFO] Файл уже существует: ").append(path).append("\n");
            return;
        }

        try {
            if (file.createNewFile()) {
                log.append("[OK] Создан файл: ").append(path).append("\n");
            } else {
                log.append("[ERROR] Не удалось создать файл: ").append(path).append("\n");
            }
        } catch (IOException e) {
            log.append("[ERROR] Ошибка при создании файла ").append(path).append("\n");
            log.append("       Причина: ").append(e.getMessage()).append("\n");
        }
    }

    private static void writeLogToFile(File dir, String fileName, String content) {
        File logFile = new File(dir, fileName);

        try (FileWriter writer = new FileWriter(logFile)) {
            writer.write(content);
            System.out.println("Лог успешно записан в: " + logFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Не удалось записать лог в файл:");
            e.printStackTrace();
        }
    }
}