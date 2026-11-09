package altamis.main;

import java.util.Random;

public class Arraysbeta {
    static Random random = new Random();

    // ─── Printing ────────────────────────────────────────────────────────────

    private static void printRow(java.util.function.IntFunction<String> fmt, int length) {
        StringBuilder sb = new StringBuilder(length * 16);
        for (int i = 0; i < length; i++) {
            sb.append(fmt.apply(i)).append(' ');
        }
        System.out.println(sb);
    }

    public static void printArray(Object[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-5s", array[i]), array.length);
    }

    public static void printArray(Object[][] array) {
        if (array == null) return;
        for (Object[] row : array) printRow(i -> String.format("%-5s", row[i]), row.length);
    }

    public static void printArray(byte[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-5d", array[i]), array.length);
    }

    public static void printArray(byte[][] array) {
        if (array == null) return;
        for (byte[] row : array) printRow(i -> String.format("%-5d", row[i]), row.length);
    }

    public static void printArray(short[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-10d", array[i]), array.length);
    }

    public static void printArray(short[][] array) {
        if (array == null) return;
        for (short[] row : array) printRow(i -> String.format("%-10d", row[i]), row.length);
    }

    public static void printArray(int[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-15d", array[i]), array.length);
    }

    public static void printArray(int[][] array) {
        if (array == null) return;
        for (int[] row : array) printRow(i -> String.format("%-15d", row[i]), row.length);
    }

    public static void printArray(long[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-10d", array[i]), array.length);
    }

    public static void printArray(long[][] array) {
        if (array == null) return;
        for (long[] row : array) printRow(i -> String.format("%-10d", row[i]), row.length);
    }

    public static void printArray(float[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-15f", array[i]), array.length);
    }

    public static void printArray(float[][] array) {
        if (array == null) return;
        for (float[] row : array) printRow(i -> String.format("%-15f", row[i]), row.length);
    }

    public static void printArray(double[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-20f", array[i]), array.length);
    }

    public static void printArray(double[][] array) {
        if (array == null) return;
        for (double[] row : array) printRow(i -> String.format("%-20f", row[i]), row.length);
    }

    public static void printArray(char[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-5c", array[i]), array.length);
    }

    public static void printArray(char[][] array) {
        if (array == null) return;
        for (char[] row : array) printRow(i -> String.format("%-5c", row[i]), row.length);
    }

    public static void printArray(boolean[] array) {
        if (array == null) return;
        printRow(i -> String.format("%-5b", array[i]), array.length);
    }

    public static void printArray(boolean[][] array) {
        if (array == null) return;
        for (boolean[] row : array) printRow(i -> String.format("%-5b", row[i]), row.length);
    }

    // ─── Populate ────────────────────────────────────────────────────────────

    public static void populate(byte[] array) {
        random.nextBytes(array);
    }

    public static void populate(byte[][] array) {
        for (byte[] row : array) populate(row);
    }

    public static void populate(byte[] array, byte base, byte maxExclusive) {
        int range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = (byte) (random.nextInt(range) + base);
    }

    public static void populate(byte[][] array, byte base, byte maxExclusive) {
        for (byte[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(short[] array) {
        for (int i = 0; i < array.length; i++)
            array[i] = (short) random.nextInt();
    }

    public static void populate(short[][] array) {
        for (short[] row : array) populate(row);
    }

    public static void populate(short[] array, short base, short maxExclusive) {
        int range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = (short) (random.nextInt(range) + base);
    }

    public static void populate(short[][] array, short base, short maxExclusive) {
        for (short[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(int[] array) {
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextInt();
    }

    public static void populate(int[][] array) {
        for (int[] row : array) populate(row);
    }

    public static void populate(int[] array, int base, int maxExclusive) {
        int range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextInt(range) + base;
    }

    public static void populate(int[][] array, int base, int maxExclusive) {
        for (int[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(long[] array) {
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextLong();
    }

    public static void populate(long[][] array) {
        for (long[] row : array) populate(row);
    }

    public static void populate(long[] array, long base, long maxExclusive) {
        long range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextLong(range) + base;
    }

    public static void populate(long[][] array, long base, long maxExclusive) {
        for (long[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(float[] array) {
        float range = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextFloat(range) + Integer.MIN_VALUE;
    }

    public static void populate(float[][] array) {
        for (float[] row : array) populate(row);
    }

    public static void populate(float[] array, float base, float maxExclusive) {
        float range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextFloat(range) + base;
    }

    public static void populate(float[][] array, float base, float maxExclusive) {
        for (float[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(double[] array) {
        double range = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextDouble(range) + Integer.MIN_VALUE;
    }

    public static void populate(double[][] array) {
        for (double[] row : array) populate(row);
    }

    public static void populate(double[] array, double base, double maxExclusive) {
        double range = maxExclusive - base;
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextDouble(range) + base;
    }

    public static void populate(double[][] array, double base, double maxExclusive) {
        for (double[] row : array) populate(row, base, maxExclusive);
    }

    public static void populate(boolean[] array) {
        for (int i = 0; i < array.length; i++)
            array[i] = random.nextBoolean();
    }

    public static void populate(boolean[][] array) {
        for (boolean[] row : array) populate(row);
    }

    public static void populate(char[] array) {
        for (int i = 0; i < array.length; i++)
            array[i] = (char) (random.nextInt(95) + 32);
    }

    public static void populate(char[][] array) {
        for (char[] row : array) populate(row);
    }
}   