import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupPeople {

    public static Map<Integer, List<String>> grouping(String wayFile) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(wayFile));

        return lines.stream()
                .filter(line -> !line.trim().isEmpty()) //Пропускает пустые строки
                .map(line ->line.split(":"))  //Разбивает на :
                .filter(part -> part.length == 2 && !part[1].trim().isEmpty())   //Убираем без номера
                .collect(Collectors.groupingBy(
                        part -> Integer.parseInt(part[1].trim()), // Ключ - номер
                        Collectors.mapping(
                                part -> normalName(part[0].trim()),   //Значение - нормализованное имя
                                Collectors.toList()
                        )
                ));

    }

    //Имя с заглавной буквой, после первой буквы все строчные
    private static String normalName(String name) {
        if (name.isEmpty()) return name;
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }
}
