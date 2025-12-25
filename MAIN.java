package main;

import java.util.Scanner;

class MAIN {
    public static void main(String[] args) {

        System.out.println("byte:");
        System.out.println("Размер: " + Byte.SIZE + " бит");
        System.out.println("Минимальное значение: " + Byte.MIN_VALUE);
        System.out.println("Максимальное значение: " + Byte.MAX_VALUE);
        System.out.println();

        System.out.println("short:");
        System.out.println("Размер: " + Short.SIZE + " бит");
        System.out.println("Минимальное значение: " + Short.MIN_VALUE);
        System.out.println("Максимальное значение: " + Short.MAX_VALUE);
        System.out.println();

        System.out.println("int:");
        System.out.println("Размер: " + Integer.SIZE + " бит");
        System.out.println("Минимальное значение: " + Integer.MIN_VALUE);
        System.out.println("Максимальное значение: " + Integer.MAX_VALUE);
        System.out.println();

        System.out.println("long:");
        System.out.println("Размер: " + Long.SIZE + " бит");
        System.out.println("Минимальное значение: " + Long.MIN_VALUE);
        System.out.println("Максимальное значение: " + Long.MAX_VALUE);
        System.out.println();

        System.out.println("float:");
        System.out.println("Размер: " + Float.SIZE + " бит");
        System.out.println("Минимальное значение: " + Float.MIN_VALUE);
        System.out.println("Максимальное значение: " + Float.MAX_VALUE);
        System.out.println();

        System.out.println("double:");
        System.out.println("Размер: " + Double.SIZE + " бит");
        System.out.println("Минимальное значение: " + Double.MIN_VALUE);
        System.out.println("Максимальное значение: " + Double.MAX_VALUE);
        System.out.println();

        System.out.println("char:");
        System.out.println("Размер: " + Character.SIZE + " бит");
        System.out.println("Минимальное значение: " + (int) Character.MIN_VALUE);
        System.out.println("Максимальное значение: " + (int) Character.MAX_VALUE);
        System.out.println();

        System.out.println("boolean:");
        System.out.println("Значения: false или true");
        System.out.println();

        Scanner sc = new Scanner(System.in);

        System.out.print("Введите int: ");
        int intValue = Integer.parseInt(sc.nextLine());
        System.out.println("int = " + intValue);
        System.out.println();

        System.out.print("Введите byte: ");
        byte byteValue = Byte.parseByte(sc.nextLine());
        System.out.println("byte = " + byteValue);
        System.out.println();

        System.out.print("Введите short: ");
        short shortValue = Short.parseShort(sc.nextLine());
        System.out.println("short = " + shortValue);
        System.out.println();

        System.out.print("Введите long: ");
        long longValue = Long.parseLong(sc.nextLine());
        System.out.println("long = " + longValue);
        System.out.println();

        System.out.print("Введите float: ");
        float floatValue = Float.parseFloat(sc.nextLine());
        System.out.println("float = " + floatValue);
        System.out.println();

        System.out.print("Введите double: ");
        double doubleValue = Double.parseDouble(sc.nextLine());
        System.out.println("double = " + doubleValue);

        sc.close();
    }
}