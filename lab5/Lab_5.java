import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Lab_5 {
    public static void main (String[] args) {

        System.out.println("Лабораторная работа №5");
        System.out.println("Задача 1.1. Шаблоны");

        Fraction fraction = new Fraction(1, 3);

        System.out.println("Создание дроби: " + fraction);
        System.out.println("Вещественное значение дроби: " + fraction.getRealValue());
        System.out.println();

        CachedFraction cachedFraction = new CachedFraction(fraction);
        System.out.println("Создан кэш");
        System.out.println();

        System.out.println("Первый вызов getRealValue (берется оригинал: " + cachedFraction.getRealValue());
        System.out.println("Второй вызов getRealValue (берется кэш): " + cachedFraction.getRealValue());

        cachedFraction.setNumerator(2);
        System.out.println("Смена числителя на 2. Вызов getRealValue: " + cachedFraction.getRealValue());
        cachedFraction.setDenominator(7);
        System.out.println("Смена знаменателя на 7. Вызов getRealValue: " + cachedFraction.getRealValue());
        System.out.println();

        System.out.println("Задача 2.1. Структурные шаблоны");

        Cat argus = new Cat("Великий Аргус III");
        CountMeow m = new CountMeow(argus);
        m.meow();
        m.meow(3);
        List<Meow_int> singleCat = new ArrayList<>();
        singleCat.add(m);
        MakeMeowAll.makeMeow(singleCat);
        System.out.println("Кот мяукал " + m.getCount() + " раз.");
        System.out.println();

        System.out.println("Задача 3.4. Список");
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 30, 44, 22, 999, 21, 22, 340));
        System.out.println("Начальный список: " + list);
        InsertAllValueL.changeList(list, 22);
        System.out.println("После изменения: " + list);
        System.out.println();

        System.out.println("Задача 4.6. Мап");
        Map<String, Abiturent> abiturents = new HashMap<>();

        abiturents.put("Праведников Иннокентий", new Abiturent("Праведников", "Иннокентий", 90, 78, 84));
        abiturents.put("Простаков Василий", new Abiturent("Простаков", "Василий", 28, 42, 61));
        abiturents.put("Жнецов Андрей", new Abiturent("Жнецов", "Андрей", 48, 51, 40));
        abiturents.put("Скачкова Екатерина", new Abiturent("Скачкова", "Екатерина", 80, 88, 84));

        for (Abiturent a : abiturents.values()) {
            if (a.admitted()) {
                System.out.println(a.getLastname() + " " + a.getName());
            }
        }
        System.out.println();


        System.out.println("Задача 5.8. Сет");
        try {
            String text = new String(Files.readAllBytes(Paths.get("RussianPrimer.txt")));
            List<Character> absents = russianText.findNoLetter((text));

            System.out.println("Количество отсутствующих букв: " + absents.size());
            System.out.println("Отсутствующие буквы: " + absents);
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        System.out.println();

        System.out.println("Задача 6.2. Очередь");
        List<Integer> listque = new ArrayList<>(Arrays.asList(1, 2, 3));
        Queue<Integer> queue = ListQueue.build((listque));
        System.out.println("Исходный список: " + listque);
        System.out.println("Очередь: " + queue);

        System.out.println();

        System.out.println("Задача 7.1. Стрим");
        List<ru.timofeev.point.Point> points = Arrays.asList(
                new ru.timofeev.point.Point(3, -123),
                new ru.timofeev.point.Point(-135, 14),
                new ru.timofeev.point.Point(0, 0),
                new ru.timofeev.point.Point(124, 0),
                new ru.timofeev.point.Point(0, -96),
                new ru.timofeev.point.Point(13, 765)
        );

        System.out.println("Исходный список: " + points);
        Polyline polyline = PointStream.toPolyline(points);
        System.out.println("Изменённый список: " +polyline);


        System.out.println();
        System.out.println("Задача 7.2.");
        try {
            Map<Integer, List<String>> result = GroupPeople.grouping("people.txt");

            System.out.println("Сгруппированные люди:");
            result.forEach((number, name) -> {
                System.out.println(number + ": " + name);
            });
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

    }
}