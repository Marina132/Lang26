package com.company;

public class Main {

    public static void main(String[] args) {
        int[] nums = new int[4];
        try {
            System.out.println("Before exception.");
            //Генерируем исключение, связанное с выходом за границы массива
            nums[7] = 10;
            System.out.println("Non-visible");

        }
	// write your code here
        catch (ArrayIndexOutOfBoundsException exc) {
            //Перехват исключения
            System.out.println("Out of bound " + exc.toString());
        }
        System.out.println("Exec. program after catch Русский язык");
    }
}
