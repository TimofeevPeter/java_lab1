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

        Cat cat = new Cat("Великий Аргус III");
        Meow_int m = new CountMeow(cat);

        MakeMeowAll.makeMeow(m);
        System.out.println("Кот мяукал " + ((CountMeow) m).getCount() + "раз.");











    }
}
