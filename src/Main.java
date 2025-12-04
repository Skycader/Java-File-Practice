// Main.java — исправленная версия (Java 8–25 совместима)
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class Main {  // Добавил public class для старых версий
    public static void main(String[] args) throws IOException {  // Классический main для совместимости
        var path = Paths.get("db.txt");  // Всегда Path — универсально

        // 1. Читаем и выводим все строки построчно (работает везде)
        Files.lines(path).forEach(System.out::println);  // Ленивое чтение, круто для больших файлов

        // 2. Добавляем в конец файла строку "user" (с \n для новой строки)
        Files.writeString(path, "\nuser", StandardOpenOption.APPEND, StandardOpenOption.CREATE);

        System.out.println("Добавлена строка: user");
    }
}