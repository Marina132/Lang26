import java.util.ArrayList;
import java.util.List;
public class Pr14 {
        //Использование лямбда-выражений для создания переменных, относящихся к функциональному интерфейсу Func1
        /*
        Func1 f = (n) -> 1.0/n;
        System.out.println("Значение f: " + f.function(10));
        Func1 f2 = (n) -> 25 + n;
        System.out.println("Значение f2: " + f2.function(25));


        List<String> list1 = new ArrayList<>();
        TipCalculator3 names1 = new TipCalculator3();
        list1 = names1.addPerson(list1, "Андрей");
        list1 = names1.addPerson(list1, "Сергей");
        list1 = names1.addPerson(list1, "Павел");
        list1 = names1.addPerson(list1, "Игорь");
        list1 = names1.addPerson(list1, "Максим");
        System.out.println(names1.getTipPercentage(list1));
        System.out.println(list1);
        list1 = names1.addPerson(list1, "Наташа");
        System.out.println(names1.getTipPercentage(list1));
        System.out.println(list1);



        List<String> plan1 = new ArrayList<>();
        plan1.add("Искитим");
        plan1.add("Бердск");
        plan1.add("Линёво");
        System.out.println("План №1: " + plan1);
        //Создание функции, которая должна возвращать новую версию плана
        List<String> plan2 = reschedule(plan1, "Черепаново", "Линёво");
        System.out.println("План №2: " + plan2);
        System.out.println("План №1: " + plan1);


        //Подсчёт общего времени гонки, за исключением времени прогревочного круга
        //Создаём список результатов по каждому кругу
        ArrayList<Double> lapTimes = new ArrayList<>();
        lapTimes.add(31.0);
        lapTimes.add(20.9);
        lapTimes.add(21.1);
        lapTimes.add(21.3);
        //Выводим общее время
        System.out.printf("Общее время: %.1fсек\n", totalTime(lapTimes));
        System.out.printf("Среднее время: %.1fсек\n", avgTime(lapTimes));
        //Изменять можем только локальные объекты внутри каждой функции
    }


    //Реализация функции totalTime, меняющее содержимое списка lapTimes
    static double totalTime(List<Double> lapTimes) {
        lapTimes.remove(0);
        double sum = 0;
        for (double x : lapTimes) {
            sum += x;
        }
        return sum;
    }

    static double avgTime(List<Double> lapTimes) {
        double time = totalTime(lapTimes); //!!! Источник ошибки
        int laps = lapTimes.size();
        return time / laps;
    }




    static double totalTime(List<Double> lapTimes) {
        List<Double> withoutWarmUp = new ArrayList<>(lapTimes); //Создание копии списка
        withoutWarmUp.remove(0);
        double sum = 0;
        for (double x : withoutWarmUp) {
            sum += x;
        }
        return sum;
    }
    static double avgTime(List<Double> lapTimes) {
        double time = totalTime(lapTimes);
        List<Double> withoutWarmUp = new ArrayList<>(lapTimes); //Создаём копию списка
        withoutWarmUp.remove(0);
        int laps = withoutWarmUp.size();
        return time / laps;
    }

    //Реализация функции, возвращающей новый план без изменения значений в предыдущем плане
    static List<String> reschedule(List<String> plan, String newCity, String beforeCity) {
        int newCityIndex = plan.indexOf(beforeCity);
        //Создание нового списка на базе списка plan, переданного функции
        List<String> rescheduled = new ArrayList<>(plan);
        rescheduled.add(newCityIndex, newCity);
        return rescheduled;


        Func1 f = (n) -> 1.0/n;
        System.out.println("Значение f: " + f.function(10));
        Func1 f2 = (n) -> 25 + n;
        System.out.println("Значение f2: " + f2.function(25));

        //Объявление интерфейсной переменной (ссылки на интерфейс)
        MyValue myVal;

        //Присваивание интерфейсной переменной ссылки на лямбда-выражение
        myVal = () -> 55.1;
        //Вычисление значения, возвращаемого методом, относящимся к лямбда-выражению
        System.out.println("Константное значение: " + myVal.getValue());
        //Объединяем объявление интерфейсной переменной и присваивание ей лямбда-выражения
        MyParamValue myPval = (n) -> n;
        System.out.println("Первое значение параметра: " + myPval.getValue(2.0));
        System.out.println("Второе значение параметра: " + myPval.getValue(5.2));
        //Неверный возвращаемый тип в лямбда-выражении не скомпилируется:
        //myVal = () -> "A";
        //Неверное количество параметров для данной интерфейсной переменной:
        //myPval = () -> Math.random();


        //Использование трех лямбда-выражений с интерфейсом NumericTest
        NumericTest isFactor = (n, d) -> (n % d) == 0;

        if(isFactor.test(10,2))
            System.out.println("2 - это делитель 10");
        if(!isFactor.test(10,3))
            System.out.println("3 - это не делитель 10");
        System.out.println();

        NumericTest lessThan = (n,m) -> (n<m);

        if(lessThan.test(2,10))
            System.out.println("2 меньше, чем 10");
        if(!lessThan.test(10, 2))
            System.out.println("10 не меньше, чем 2");

        System.out.println();

        NumericTest absEqual = (n,m) -> (n<0 ? -n : n) == (m<0 ? -m : m);
        if(absEqual.test(4,-4))
            System.out.println("Абсолютные значения 4 и -4 равны");
        if(!absEqual.test(4, -5))
            System.out.println("Абсолютные значения 4 и -5 различны");

        //Определяем, что первая строка - это подстрока второй строки
        StringTest isIn = (a,b) -> b.indexOf(a) != -1;
        String str = "Тестовая строка";
        System.out.println("Проверяемая строка: " + str);
        if(isIn.test("стр",str))
            System.out.println("Строка \"стр\" найдена");
        else
            System.out.println("Строка \"стр\" не найдена");
        if(isIn.test("рст", str))
            System.out.println("Строка \"рст\" найдена");
        else
            System.out.println("Строка \"рст\" не найдена");

        //Блочные лямбда-выражения
        NumericFunc smallestF = (n) -> {
            int result = 1;
            n = n < 0 ? -n : n;
            for (int i=2; i <= n/i; i++)
                if((n% i) == 0) {
                    result = i;
                    break;
                }
            return result;
        };
        System.out.println("Наименьший делитель 12: " + smallestF.func(12));
        System.out.println("Наименьший делитель 11: " + smallestF.func(11));

        // Использование обобщенного функционального интерфейса SomeTest
        SomeTest<Integer> genericIsFactor = (n, d) -> (n % d) == 0;
        if (genericIsFactor.test(10, 2)) {
            System.out.println("2 - делитель 10");
        }
        System.out.println();

        SomeTest<Double> doubleIsFactor = (n, d) -> (n % d) == 0;
        if (doubleIsFactor.test(212.0, 4.0)) {
            System.out.println("4.0 - делитель 212.0");
        }

        SomeTest<String> genericStringContains = (a, b) -> a.indexOf(b) != -1;
        String testString = "Тестовая строка";
        System.out.println("Проверяемая строка: " + testString);
        if (genericStringContains.test(testString, "Тест")) {
            System.out.println("Строка \"Тест\" найдена");
        } else {
            System.out.println("Строка \"Тест\" не найдена");
        }
        System.out.println();
        // Передача лямбда-функции в виде параметра метода
        // Реверсирование строки
        String inString = "Строка для проверки";
        String outStr;
        System.out.println("Входная строка: " + inString);
        StringFunc reverse = (text) -> {
            String result = "";
            for (int i = text.length() - 1; i >= 0; i--)
                result += text.charAt(i);
            return result;
        };
        outStr = changeStr(reverse, inString);
        System.out.println("Строка после реверсирования: " + outStr);

        // Инверсия регистра
        outStr = changeStr((value) -> {
            String result = "";
            char ch;
            for (int i = 0; i < value.length(); i++) {
                ch = value.charAt(i);
                if (Character.isUpperCase(ch))
                    result += Character.toLowerCase(ch);
                else
                    result += Character.toUpperCase(ch);
            }
            return result;
        }, inString);
        System.out.println("Инверсия регистра: " + outStr);

        // Замена пробелов подчёркиваниями
        outStr = changeStr((value) -> value.replace(' ', '_'), inString);
        System.out.println("Строка после замены пробелов: " + outStr);
    }

    // Метод принимает лямбда-функцию в качестве первого параметра
    static String changeStr(StringFunc sf, String s) {
        return sf.func(s);
    }

         */
}
