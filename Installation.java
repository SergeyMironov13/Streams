import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Installation {
    public static void main(String[] args) {
        String gamesPath = "/Users/sermironov/Desktop/Games";

        StringBuilder log = new StringBuilder();

        try {
            File srcDir = new File(gamesPath + "/src");
            File resDir = new File(gamesPath + "/res");
            File savegamesDir = new File(gamesPath + "/savegames");
            File tempDir = new File(gamesPath + "/temp");

            if (srcDir.mkdir()) {
                log.append("Каталог ").append(srcDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(srcDir.getPath()).append(" не был создан\n");
            }

            if (resDir.mkdir()) {
                log.append("Каталог ").append(resDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(resDir.getPath()).append(" не был создан\n");
            }

            if (savegamesDir.mkdir()) {
                log.append("Каталог ").append(savegamesDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(savegamesDir.getPath()).append(" не был создан\n");
            }

            if (tempDir.mkdir()) {
                log.append("Каталог ").append(tempDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(tempDir.getPath()).append(" не был создан\n");
            }

            File mainDir = new File(gamesPath + "/src/main");
            File testDir = new File(gamesPath + "/src/test");

            if (mainDir.mkdir()) {
                log.append("Каталог ").append(mainDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(mainDir.getPath()).append(" не был создан\n");
            }

            if (testDir.mkdir()) {
                log.append("Каталог ").append(testDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(testDir.getPath()).append(" не был создан\n");
            }

            File mainFile = new File(gamesPath + "/src/main/Main.java");
            File utilsFile = new File(gamesPath + "/src/main/Utils.java");

            try {
                if (mainFile.createNewFile()) {
                    log.append("Файл ").append(mainFile.getPath()).append(" успешно создан\n");
                } else {
                    log.append("Файл ").append(mainFile.getPath()).append(" не был создан\n");
                }
            } catch (IOException e) {
                log.append("Ошибка при создании файла ").append(mainFile.getPath())
                        .append(": ").append(e.getMessage()).append("\n");
            }

            try {
                if (utilsFile.createNewFile()) {
                    log.append("Файл ").append(utilsFile.getPath()).append(" успешно создан\n");
                } else {
                    log.append("Файл ").append(utilsFile.getPath()).append(" не был создан\n");
                }
            } catch (IOException e) {
                log.append("Ошибка при создании файла ").append(utilsFile.getPath())
                        .append(": ").append(e.getMessage()).append("\n");
            }

            File drawablesDir = new File(gamesPath + "/res/drawables");
            File vectorsDir = new File(gamesPath + "/res/vectors");
            File iconsDir = new File(gamesPath + "/res/icons");

            if (drawablesDir.mkdir()) {
                log.append("Каталог ").append(drawablesDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(drawablesDir.getPath()).append(" не был создан\n");
            }

            if (vectorsDir.mkdir()) {
                log.append("Каталог ").append(vectorsDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(vectorsDir.getPath()).append(" не был создан\n");
            }

            if (iconsDir.mkdir()) {
                log.append("Каталог ").append(iconsDir.getPath()).append(" успешно создан\n");
            } else {
                log.append("Каталог ").append(iconsDir.getPath()).append(" не был создан\n");
            }

            File tempFile = new File(gamesPath + "/temp/temp.txt");

            try {
                if (tempFile.createNewFile()) {
                    log.append("Файл ").append(tempFile.getPath()).append(" успешно создан\n");
                } else {
                    log.append("Файл ").append(tempFile.getPath()).append(" не был создан\n");
                }
            } catch (IOException e) {
                log.append("Ошибка при создании файла ").append(tempFile.getPath())
                        .append(": ").append(e.getMessage()).append("\n");
            }

            try (FileWriter writer = new FileWriter(tempFile)) {
                writer.write(log.toString());
                System.out.println("Лог успешно записан в файл: " + tempFile.getPath());
            } catch (IOException e) {
                System.err.println("Ошибка при записи лога в файл: " + e.getMessage());
            }

            System.out.println("\n=== СОДЕРЖАНИЕ ЛОГА ===");
            System.out.println(log.toString());

        } catch (Exception e) {
            System.err.println("Общая ошибка: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
