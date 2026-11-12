import java.awt.image.VolatileImage;

public class Pr13 {
    public static void main (String[] args) {
        /*
        //Обобщение
        Gen<Integer> iOb;
        //Создание объекта Gen<Integer>
        iOb = new Gen<Integer>(88);
        //Отображение типа данных, используемых iOb
        iOb.showType();
        //Получаем значение iOb
        int v = iOb.getOb();
        System.out.println("Значение из iOb: " + v);
        System.out.println();

        //Создане объекта Gen<String>
        Gen<String> strOb = new Gen<String>("Проерка работы обработки");
        //Отображаем тип данных, используемых strOb
        strOb.showType();
        //Получаем значение strOb
        String str = strOb.getOb();
        System.out.println("Значение: " + str);

        System.out.println("\n\n");
        //Создаем новые объекты
        TwoGen<Integer, String> tgObj = new TwoGen<Integer, String>(88, "Обобщение");
        //Отображение типов
        tgObj.showTypes();
        int v1 = tgObj.getOb1();
        System.out.println("Значение 1: " + v1);
        String str1 = tgObj.getOb2();
        System.out.println("Значение 2: " + str1);




        //Создаем объект типа Integer
        NumericFns<Integer> iOb = new NumericFns<Integer>(5);
        System.out.println("Обратная величина iOb: " + iOb.obrV());
        System.out.println("Дробная часть iOb: " + iOb.obrV());
        System.out.println();

        //Создаем объект типа Double
        NumericFns<Double> dOb = new NumericFns<Double>(5.5);
        System.out.println("Обратная величина dOb: " + dOb.obrV());
        System.out.println("Дробная часть dOb: " + dOb.obrV());
        System.out.println("\n\n");
        //Ошибочное использование типа данных String:
        //NumericFns<String> strOb = new NumericFns<String>("Неверное использование типа \"String\"");
        Pair<Integer, Integer> x = new Pair<Integer, Integer>(1, 1);
        x.showType();
        x.test();
        System.out.println("\n\n");
        Pair<Number, Double> y = new Pair<Number, Double>(1, 1.0);
        y.showType();
        y.test();
        System.out.println("\n\n");
        Pair<String, String> str = new Pair<String, String>("", "Строка");
        str.showType();
        str.test();

        System.out.println("\n\n");
        //Использование подставочного знака в методе NumericFns1.absEqual(...)
        NumericFns1<Integer> iOb1 = new NumericFns1<Integer>(6);
        NumericFns1<Double> dOb1 = new NumericFns1<Double>(-6.0);
        NumericFns1<Long> lOb1 = new NumericFns1<Long>(5L);
        System.out.println("Сравнение iOb1 и dOb1: ");
        if (iOb1.absEqual(dOb1))
            System.out.println("Абсолютные значения одинаковы");
        else
            System.out.println("Абсолютные значения отличаются");
        System.out.println();
        System.out.println("Сравнение iOb1 и lOb1: ");
        if (iOb1.absEqual(lOb1))
            System.out.println("Абсолютные значения одинаковы");
        else
            System.out.println("Абсолютные значения отличаются");
        System.out.println();

         */
        A a = new A();
        B b = new B();
        C c = new C();
        D d = new D();

        Gen<A> w = new Gen<A>(a);
        Gen<B> w1 = new Gen<B>(b);
        Gen<C> w2 = new Gen<C>(c);
        Gen<D> w3 = new Gen<D>(d);

        test(w);
        test(w1);
        test(w2);
        //Вызов метода тест с параметром w3 не допускается так как объект w3 не относится к классу
        //с ограниченным типом данных (<? extends A>)
        //test(w3);

        //Для установления верхней границы аргументов с подстановочным знаком используется extends:
        //Для нижней границы используется super:
        //<? super подкласс>

    }
    //Метод для демонстрации использлвания обобщенного метода
    static <T extends Comparable<T>, V extends  T> boolean arraysEqual(T[] x, V[] y) {
        if (x.length != y.length)
            return false;
        for (int i = 0; i < x.length; i++)
            if (!x[i].equals(y[i]))
                return false;
        return true;
    

    }

    //Метод для демонстрации ограничений типов с использованием подстановочного знака
    static void test(Gen<? extends A> o) {
        System.out.println("Тип объекта совместим с классом А");
    }
}
class A {

}
class B extends A {

}
class C extends  A {

}
class D {

}
