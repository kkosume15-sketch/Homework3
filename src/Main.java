
public class Main {
    public static void main(String[] args) {

        // Задание 1. Переменные разных типов

        int intNumber = 25;
        byte byteNumber = 10;
        short shortNumber = 1500;
        long longNumber = 9876543210L;
        float floatNumber = 12.5f;
        double doubleNumber = 25.75;

        System.out.println("Значение переменной intNumber с типом int равно " + intNumber);
        System.out.println("Значение переменной byteNumber с типом byte равно " + byteNumber);
        System.out.println("Значение переменной shortNumber с типом short равно " + shortNumber);
        System.out.println("Значение переменной longNumber с типом long равно " + longNumber);
        System.out.println("Значение переменной floatNumber с типом float равно " + floatNumber);
        System.out.println("Значение переменной doubleNumber с типом double равно " + doubleNumber);


        // Задание 2. Инициализация переменных

        double number1 = 27.12;
        long number2 = 987678965549L;
        float number3 = 2.786f;
        int number4 = 569;
        short number5 = -159;
        short number6 = 27897;
        int number7 = 67;
        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);
        System.out.println(number4);
        System.out.println(number5);
        System.out.println(number6);
        System.out.println(number7);

        // Задание 3. Распределение бумаги

        int students1 = 23;
        int students2 = 27;
        int students3 = 30;
        int paperSheets = 480;

        int totalStudents = students1 + students2 + students3;
        int sheetsPerStudent = paperSheets / totalStudents;

        System.out.println("Каждому ученику достанется " + sheetsPerStudent + " листов бумаги");


        // Задание 4. Производство бутылок

        int bottlesPerTwoMinutes = 16;
        int bottlesPerMinute = bottlesPerTwoMinutes / 2;

        int bottlesIn20Minutes = bottlesPerMinute * 20;
        int bottlesInDay = bottlesPerMinute * 60 * 24;
        int bottlesInThreeDays = bottlesInDay * 3;
        int bottlesInMonth = bottlesInDay * 30;

        System.out.println("За 20 минут произведено " + bottlesIn20Minutes + " бутылок");
        System.out.println("За сутки произведено " + bottlesInDay + " бутылок");
        System.out.println("За 3 дня произведено " + bottlesInThreeDays + " бутылок");
        System.out.println("За месяц произведено " + bottlesInMonth + " бутылок");


        // Задание 5. Банки краски

        int totalCans = 120;
        int whitePerClass = 2;
        int brownPerClass = 4;
        int cansPerClass = whitePerClass + brownPerClass;

        int classes = totalCans / cansPerClass;
        int whiteCans = classes * whitePerClass;
        int brownCans = classes * brownPerClass;

        System.out.println("Количество классов: " + classes);
        System.out.println("Белых банок: " + whiteCans);
        System.out.println("Коричневых банок: " + brownCans);


        // Задание 6. Вес завтрака

        int bananas = 5;
        int bananaWeight = 80;

        int milk = 2;
        int milkWeight = 105;

        int iceCream = 2;
        int iceCreamWeight = 100;

        int eggs = 4;
        int eggWeight = 70;

        int totalBreakfastWeight =
                bananas * bananaWeight
                        + milk * milkWeight
                        + iceCream * iceCreamWeight
                        + eggs * eggWeight;

        double breakfastWeightKg = totalBreakfastWeight / 1000.0;

        System.out.println("Вес завтрака в граммах: " + totalBreakfastWeight);
        System.out.println("Вес завтрака в килограммах: " + breakfastWeightKg);


        // Задание 7. Математический расчёт количества дней

        int totalGrams = 7000;
        int firstRate = 250;
        int secondRate = 500;

        int firstDays = totalGrams / firstRate;
        int secondDays = totalGrams / secondRate;
        double averageDays = (firstDays + secondDays) / 2.0;

        System.out.println("Первый расчёт: " + firstDays + " дней");
        System.out.println("Второй расчёт: " + secondDays + " дней");
        System.out.println("Среднее количество дней: " + averageDays);


        // Задание 8. Повышение зарплаты на 10%

        int mashaSalary = 67760;
        int denisSalary = 83690;
        int kristinaSalary = 76230;

        double mashaNewSalary = mashaSalary * 1.10;
        double denisNewSalary = denisSalary * 1.10;
        double kristinaNewSalary = kristinaSalary * 1.10;

        double mashaDifference = mashaNewSalary - mashaSalary;
        double denisDifference = denisNewSalary - denisSalary;
        double kristinaDifference = kristinaNewSalary - kristinaSalary;

        System.out.println("Маша: новая зарплата " + mashaNewSalary);
        System.out.println("Годовая разница Маши: " + mashaDifference * 12);

        System.out.println("Денис: новая зарплата " + denisNewSalary);
        System.out.println("Годовая разница Дениса: " + denisDifference * 12);

        System.out.println("Кристина: новая зарплата " + kristinaNewSalary);
        System.out.println("Годовая разница Кристины: " + kristinaDifference * 12);
    }
}
