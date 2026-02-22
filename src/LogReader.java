import java.io.BufferedReader;
import java.io.FileReader;

public class LogReader {

    public static void readLogs(String filePath, LogLevel level) {

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains(level.toString())) {
                    System.out.println(line);
                }
            }

            reader.close();
        } catch (Exception e) {
            System.out.println("Ошибка чтения файла");
        }
    }
}