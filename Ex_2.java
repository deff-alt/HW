package HomeWork;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Ex_2 {
    public static void main(String[] args) {
        GameProgress progress1 = new GameProgress(100, 10, 1, 0.0);
        GameProgress progress2 = new GameProgress(85, 8, 2, 150.5);
        GameProgress progress3 = new GameProgress(50, 5, 5, 1200.0);

        String saveDir = "src/HomeWork/Games/savegames";
        List<String> savedFiles = new ArrayList<>();

        savedFiles.add(saveGame(saveDir + "/save1.dat", progress1));
        savedFiles.add(saveGame(saveDir + "/save2.dat", progress2));
        savedFiles.add(saveGame(saveDir + "/save3.dat", progress3));

        String zipPath = saveDir + "/saves.zip";
        zipFiles(zipPath, savedFiles);

        deleteFiles(savedFiles);
    }

    public static String saveGame(String filePath, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(progress);
            System.out.println("Сохранение успешно записано в: " + filePath);
            return filePath;

        } catch (IOException e) {
            System.err.println("Ошибка при сохранении игры: " + e.getMessage());
            return null;
        }
    }

    public static void zipFiles(String zipPath, List<String> filesToZip) {
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath))) {

            for (String filePath : filesToZip) {
                if (filePath == null) continue;

                File file = new File(filePath);
                if (!file.exists()) {
                    System.err.println("Файл не найден: " + filePath);
                    continue;
                }

                try (FileInputStream fis = new FileInputStream(file)) {
                    ZipEntry entry = new ZipEntry(file.getName());
                    zos.putNextEntry(entry);

                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = fis.read(buffer)) > 0) {
                        zos.write(buffer, 0, length);
                    }

                    zos.closeEntry();
                    System.out.println("Файл добавлен в архив: " + filePath);
                } catch (IOException e) {
                    System.err.println("Ошибка при добавлении файла в архив: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.err.println("Ошибка при создании архива: " + e.getMessage());
        }
    }

    public static void deleteFiles(List<String> filesToDelete) {
        for (String filePath : filesToDelete) {
            if (filePath == null) continue;

            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Файл удален: " + filePath);
            } else {
                System.err.println("Не удалось удалить файл: " + filePath);
            }
        }
    }
}

class GameProgress implements Serializable {
    private static final long serialVersionUID = 1L;

    private int health;
    private int weapons;
    private int lvl;
    private double distance;

    public GameProgress(int health, int weapons, int lvl, double distance) {
        this.health = health;
        this.weapons = weapons;
        this.lvl = lvl;
        this.distance = distance;
    }

    @Override
    public String toString() {
        return "GameProgress{" +
                "health=" + health +
                ", weapons=" + weapons +
                ", lvl=" + lvl +
                ", distance=" + distance +
                '}';
    }
}