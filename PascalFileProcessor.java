import java.io.*;
import java.util.Scanner;

public class PascalFileProcessor {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            System.out.print("Оролтын файлын нэр оруулна уу: ");
            String fileName = scanner.nextLine();

            // Хоосон нэр шалгах
            if (fileName.trim().isEmpty()) {
                System.out.println("Алдаа: Файлын нэр хоосон байж болохгүй. Програмаас гарч байна.");
                return;
            }

            System.out.println("Файлаас уншиж байна: " + fileName);

            reader = new BufferedReader(new FileReader(fileName));
            writer = new BufferedWriter(new FileWriter("output.txt"));

            String line;

            while ((line = reader.readLine()) != null) {
                String pascal = toPascalCase(line);
                writer.write(pascal);
                writer.newLine();
            }

            System.out.println("output.txt-д бичиж дууслаа.");

        }
        catch (FileNotFoundException e) {
            System.out.println("Алдаа: Файл '" + e.getMessage() + "' олдсонгүй.");
        }
        catch (IOException e) {
            System.out.println("Алдаа: Файл унших/бичих үед асуудал гарлаа.");
        }
        finally {
            try {
                if (reader != null)
                    reader.close();

                if (writer != null)
                    writer.close();

            } catch (IOException e) {
                System.out.println("Нөөц хаах үед алдаа гарлаа.");
            }

            scanner.close();
        }
    }


    public static String toPascalCase(String line) {

        String[] words = line.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {

            if (word.length() > 0) {
                String first = word.substring(0,1).toUpperCase();
                String rest = word.substring(1).toLowerCase();

                result.append(first).append(rest);
            }
        }

        return result.toString();
    }
}