import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class SaveGame {
    public static void main(String[] args) {
        String savegamesPath = "/Users/sermironov/Desktop/Games/savegames";

        GameProgress progress1 = new GameProgress(100, 12, 13, 111);
        GameProgress progress2 = new GameProgress(75, 10, 11, 102);
        GameProgress progress3 = new GameProgress(50, 7, 15, 135);

        List<String> savedFiles = new ArrayList<>();

        String file1 = savegamesPath + "save1.dat";
        String file2 = savegamesPath + "save2.dat";
        String file3 = savegamesPath + "save3.dat";

        if (saveGame(file1, progress1)) {
            savedFiles.add(file1);
            System.out.println("Сохранение 1 создано: " + progress1);
        }

        if (saveGame(file2, progress2)) {
            savedFiles.add(file2);
            System.out.println("Сохранение 2 создано: " + progress2);
        }

        if (saveGame(file3, progress3)) {
            savedFiles.add(file3);
            System.out.println("Сохранение 3 создано: " + progress3);
        }

        String zipPath = savegamesPath + "/saves.zip";
        if (zipFiles(zipPath, savedFiles)) {
            System.out.println("Файлы успешно заархивированы в: " + zipPath);

            deleteFiles(savedFiles);
        } else {
            System.out.println("Ошибка при архивации файлов");
        }
    }

    private static void deleteFiles(List<String> files) {
        int deletedCount = 0;

        for (String filePath : files) {
            File file = new File(filePath);
            if (file.delete()) {
                System.out.println("Файл удален: " + filePath);
                deletedCount++;
            } else {
                System.out.println("Не удалось удалить файл: " + filePath);
            }
        }

        System.out.println("Удалено файлов: " + deletedCount + " из " + files.size());
    }

    private static boolean zipFiles(String zipPath, List<String> files) {
        try (FileOutputStream fos = new FileOutputStream(zipPath);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            for (String filePath : files) {
                File file = new File(filePath);
                if (!file.exists()) {
                    System.out.println("Файл не найден: " + filePath);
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
                    System.out.println("Файл добавлен в архив: " + file.getName());

                } catch (IOException e) {
                    System.out.println("Ошибка при чтении файла " + filePath + ": " + e.getMessage());
                }
            }
            return true;

        } catch (IOException e) {
            System.out.println("Ошибка при создании архива: " + e.getMessage());
            return false;
        }
    }

    private static boolean saveGame(String filePath, GameProgress progress) {
        try (FileOutputStream fos = new FileOutputStream(filePath);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(progress);
            return true;

        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла " + filePath + ": " + e.getMessage());
            return false;
        }
    }
}
