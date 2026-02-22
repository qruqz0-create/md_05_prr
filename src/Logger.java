import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDateTime;

public class Logger {

    private static Logger instance;   // один объект
    private LogLevel currentLevel;
    private String filePath;

    // приватный конструктор
    private Logger() {
        loadConfig();
    }

    // получение экземпляра
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    // изменение уровня логирования
    public void setLogLevel(LogLevel level) {
        this.currentLevel = level;
    }

    // запись в файл
    public synchronized void log(String message, LogLevel level) {

        if (level.ordinal() >= currentLevel.ordinal()) {
            try {
                FileWriter writer = new FileWriter(filePath, true);
                writer.write(LocalDateTime.now() + " [" + level + "] " + message + "\n");
                writer.close();
            } catch (IOException e) {
                System.out.println("Ошибка записи в файл");
            }
        }
    }

    // загрузка конфигурации из файла
    private void loadConfig() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("config.txt"));
            filePath = reader.readLine();
            currentLevel = LogLevel.valueOf(reader.readLine());
            reader.close();
        } catch (Exception e) {
            filePath = "log.txt";
            currentLevel = LogLevel.INFO;
        }
    }
}