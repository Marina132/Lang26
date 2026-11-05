import java.io.*;
public class Ch10 {
    public static void main(String[] args) throws IOException {
        System.out.println("Классы ввода-вывода");
        /*Чтение массива байтов с клавиатуры
        byte[] data = new byte[10];
        System.out.println("Введите последовательность символов в одну строку");
        System.in.read(data);
        System.out.print("Введенные символы: ");
        for(int i = 0; i < data.length; i++)
            System.out.print((char) data[i]);
        System.out.println();

        //Использование метода System.out.write()
        int b;
        b = 'X';
        System.out.write(b);
        System.out.write('\n');

        //Отображение содержимого текстового файла
        int i;
        FileInputStream fin;
        //Проверяется параметр при запуске программы
        if(args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Не удалось открыть файл " + args[0]);
            return;
        }
        try {
            //Чтение байтов последовательно до признака окончания файла
            System.out.println("Содержание файла " + args[0] + ":");
            do {
                i = fin.read();
                if (i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.print("Произошла ошибка при чтении файла " + args[0]);
        }
        try {
            fin.close();
        }
        catch (IOException exc) {
            System.out.println("Не удалось закрыть файл");
        }
    }



        //Закртие файла при помощи инструкции finally

        int i;
        //Инициализация переменной fin
        FileInputStream fin = null;
        //Проверяется параметр при запуске программы
        if(args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        try {
            fin = new FileInputStream(args[0]);
        }
        catch (FileNotFoundException exc) {
            System.out.println("Не удалось открыть файл " + args[0]);
            return;
        }
        try {
            //Чтение байтов последовательно до признака окончания файла
            System.out.println("Содержание файла " + args[0] + ":");
            do {
                i = fin.read();
                if (i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.print("Произошла ошибка при чтении файла " + args[0]);
        }
        finally {
            //Закрытие файла при возникновении любого исключения при завершении программы
            try {
                if (fin != null)
                    fin.close();
            } catch (IOException exc) {
                System.out.println("Ошибка при закрытии файла");
            }
        }



        //Копирование текстового файла
        int i;
        FileInputStream fin = null;
        FileOutputStream fout = null;
        //Проверяем правильное количество параметров
        if (args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя исходного файла> <имя целого файла>");
        }
        //Процесс копирования байтов
        try {
            fin = new FileInputStream(args[0]);
            fout = new FileOutputStream(args[1]);
            System.out.println("Начало копирования " + args[0] + " в " + args[1]);
            System.out.println("...");

            do {
                i = fin.read();
                if (i != -1)
                    fout.write(i);
            } while (i != -1);
            System.out.println("Файл скопирован");
        }
        catch (IOException exc) {
            System.out.println("Ошибка при вводе или выводе информации " + exc);
        }
        finally {
            try {
                if (fin != null)
                    fin.close();
            }
            catch (IOException exc) {
                System.out.println("Не удалось закрыть файл " + exc);
            }
            try {
                if (fout != null)
                    fout.close();
            }
            catch (IOException exc) {
                System.out.println("Не удалось закрыть файл " + exc);
            }
        }




        int i;
        //Проверяется параметр при запуске программы
        if(args.length != 1) {
            System.out.println("Запуск программы: java Pr10 <имя_файла>");
            return;
        }
        //Использование try с ресурсами
        try(FileInputStream fin = new FileInputStream(args[0])) {
            //Чтение байтов последовательно до признака окончания файла
            System.out.println("Содержание файла " + args[0] + ":");
            do {
                i = fin.read();
                if (i != -1)
                    System.out.print((char) i);
            } while (i != -1);
        }
        catch (IOException exc) {
            System.out.print("Произошла ошибка при чтении файла " + args[0]);
        }



        //Копирование файла при помощи try с ресурсами
        int i;
        //Проверяем правильное количество параметров
        if (args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя исходного файла> <имя целого файла>");
        }
        //Процесс копирования байтов
        try (FileInputStream fin = new FileInputStream(args[0]);
            FileOutputStream fout = new FileOutputStream(args[1])) {
            System.out.println("Начало копирования " + args[0] + " в " + args[1]);
            System.out.println("...");

            do {
                i = fin.read();
                if (i != -1)
                    fout.write(i);
            } while (i != -1);
            System.out.println("Файл скопирован");
        }
        catch (IOException exc) {
            System.out.println("Ошибка при вводе или выводе информации " + exc);
        }


        //Запись и чтение двоичных данных
        int i = 11;
        double d = 1023.56;
        boolean b = true;
        try (DataOutputStream dataOut =
                     new DataOutputStream(new FileOutputStream("testdata"))) {

            System.out.println("Записывается " + i);
            dataOut.writeInt(i);

            System.out.println("Записывается " + d);
            dataOut.writeDouble(d);

            System.out.println("Записывается " + b);
            dataOut.writeBoolean(b);

            System.out.println("Записывается " + 12.2 * 7.4);
            dataOut.writeDouble(12.2*7.4);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при записи");
            return;
        }

        //Чтение записи значений
        try (DataInputStream dataIn =
                new DataInputStream(new FileInputStream("testdata"))) {
            i = dataIn.readInt();
            System.out.println("Прочитали " + i);

            d = dataIn.readDouble();
            System.out.println("Прочитали " + d);

            b = dataIn.readBoolean();
            System.out.println("Прочитали " + b);

            d = dataIn.readDouble();
            System.out.println("Прочитали " + d);
        }
        catch (IOException exc) {
            System.out.println("Ошибка при чтении данных");
        }



        //Сравнение файлов
        int i1=0, j=0;
        //Проверка параметров запуска программы
        //Проверяем привильное количество параметров
        if (args.length != 2) {
            System.out.println("Запуск программы: java Pr10 <имя 1-ого файла> <имя 2-ого файла>");
            return;
        }
        //Процесс сравнения
        try (FileInputStream f1 = new FileInputStream(args[0]);
            FileInputStream f2 = new FileInputStream(args[1])) {
            do {
                i1 = f1.read();
                j = f2.read();
                if (i1 != j)
                    break;
            } while (i1 != -1 && j != -1);
            if (i1 != j)
                System.out.println("Содержимой файлов отличается");
            else
                System.out.println("Содержимое файлов совпадает");
        }
        catch (IOException exc) {
            System.out.println("Ошибка ввода-вывода " + exc);
        }





        //Использование класса FileReader
        string s;
        try {
            BufferedReader br = new
                    BufferedReader(new FileReader("text11.txt")) {
                while((s=br.readline())!=null)

                        {
                            System.out.println(s);
                        }
                    } catch(IOException exc){
                System.out.println("Ошибка ввода-вывода: " + exc);
            }
        }


         */
        //Чтение из учтройств ввода числовых значений
        //Программа запрашивает ввод с клавиатуры нескольких значений, после чего вычисляет из средних
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str;
        int n;
        double sum = 0.0;
        double avg, t;
        System.out.println("Введите количество ожидаемых значений ");
        str = br.readLine();
        try {
            n = Integer.parseInt(str);
        }
        catch (NumberFormatException exc) {
            System.out.println("Недопустимый формат");
            n = 0;
        }
        System.out.println("Введите " + n + " вещественных значений");
        for (int i=0; i<n; i++) {
            System.out.println(": ");
            str = br.readLine();
            try {
                t = Double.parseDouble(str);
            }
            catch (NumberFormatException exc) {
                System.out.println("Недопустимый числово формат");
                t = 0.0;
            }
            sum += t;
        }
        avg = sum/n;
        System.out.println("Среднее значение введенного массива чисел: " + avg);



    }
}

