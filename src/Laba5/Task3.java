package Laba5;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int num1 = in.nextInt();
        System.out.print("Введите второе число: ");
        int num2 = in.nextInt();

        intFields obj1 = new intFields();
        intFields obj2 = new intFields(num1);
        intFields obj3 = new intFields(num1, num2);

        System.out.printf("Объект с передачи без аргументов: " + obj1 + "\n");
        System.out.printf("Объект с передачей одного аргумента: " + obj2 + "\n");
        System.out.printf("Объект с передачей двух аргументов: " + obj3 + "\n");
    }

    static class intFields {
        private int number1;
        private int number2;

        public intFields() {
            this.number1 = 0;
            this.number2 = 0;
        }

        public intFields(int value) {
            this.number1 = value;
            this.number2 = value;
        }

        public intFields(int field1, int field2) {
            this.number1 = field1;
            this.number2 = field2;
        }

        public String toString() {
            return "intFields number1 = " + number1 + "," + " number2 = " + number2;
        }
    }
}
