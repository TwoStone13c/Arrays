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
    
 // ==================== BYTE ====================

    public static byte[] newRandomSize1dArrayByte() {
        int size = random.nextInt(1000);
        return new byte[size];
    }

    public static byte[] newRandomSize1dArrayByte(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new byte[size];
    }

    public static byte[][] newRandomSize2dArrayByte() {
        int size = random.nextInt(1000);
        return new byte[size][size];
    }

    public static byte[][] newRandomSize2dArrayByte(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new byte[size][size];
    }

    public static byte[][] newRandomSize2dArrayByte(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new byte[size1][size2];
    }

    // ==================== SHORT ====================

    public static short[] newRandomSize1dArrayShort() {
        int size = random.nextInt(1000);
        return new short[size];
    }

    public static short[] newRandomSize1dArrayShort(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new short[size];
    }

    public static short[][] newRandomSize2dArrayShort() {
        int size = random.nextInt(1000);
        return new short[size][size];
    }

    public static short[][] newRandomSize2dArrayShort(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new short[size][size];
    }

    public static short[][] newRandomSize2dArrayShort(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new short[size1][size2];
    }

    // ==================== LONG ====================

    public static long[] newRandomSize1dArrayLong() {
        int size = random.nextInt(1000);
        return new long[size];
    }

    public static long[] newRandomSize1dArrayLong(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new long[size];
    }

    public static long[][] newRandomSize2dArrayLong() {
        int size = random.nextInt(1000);
        return new long[size][size];
    }

    public static long[][] newRandomSize2dArrayLong(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new long[size][size];
    }

    public static long[][] newRandomSize2dArrayLong(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new long[size1][size2];
    }

    // ==================== FLOAT ====================

    public static float[] newRandomSize1dArrayFloat() {
        int size = random.nextInt(1000);
        return new float[size];
    }

    public static float[] newRandomSize1dArrayFloat(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new float[size];
    }

    public static float[][] newRandomSize2dArrayFloat() {
        int size = random.nextInt(1000);
        return new float[size][size];
    }

    public static float[][] newRandomSize2dArrayFloat(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new float[size][size];
    }

    public static float[][] newRandomSize2dArrayFloat(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new float[size1][size2];
    }

    // ==================== DOUBLE ====================

    public static double[] newRandomSize1dArrayDouble() {
        int size = random.nextInt(1000);
        return new double[size];
    }

    public static double[] newRandomSize1dArrayDouble(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new double[size];
    }

    public static double[][] newRandomSize2dArrayDouble() {
        int size = random.nextInt(1000);
        return new double[size][size];
    }

    public static double[][] newRandomSize2dArrayDouble(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new double[size][size];
    }

    public static double[][] newRandomSize2dArrayDouble(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new double[size1][size2];
    }

    // ==================== CHAR ====================

    public static char[] newRandomSize1dArrayChar() {
        int size = random.nextInt(1000);
        return new char[size];
    }

    public static char[] newRandomSize1dArrayChar(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new char[size];
    }

    public static char[][] newRandomSize2dArrayChar() {
        int size = random.nextInt(1000);
        return new char[size][size];
    }

    public static char[][] newRandomSize2dArrayChar(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new char[size][size];
    }

    public static char[][] newRandomSize2dArrayChar(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new char[size1][size2];
    }

    // ==================== BOOLEAN ====================

    public static boolean[] newRandomSize1dArrayBoolean() {
        int size = random.nextInt(1000);
        return new boolean[size];
    }

    public static boolean[] newRandomSize1dArrayBoolean(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new boolean[size];
    }

    public static boolean[][] newRandomSize2dArrayBoolean() {
        int size = random.nextInt(1000);
        return new boolean[size][size];
    }

    public static boolean[][] newRandomSize2dArrayBoolean(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new boolean[size][size];
    }

    public static boolean[][] newRandomSize2dArrayBoolean(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new boolean[size1][size2];
    }

    // ==================== STRING (Object) ====================

    public static String[] newRandomSize1dArrayString() {
        int size = random.nextInt(1000);
        return new String[size];
    }

    public static String[] newRandomSize1dArrayString(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new String[size];
    }

    public static String[][] newRandomSize2dArrayString() {
        int size = random.nextInt(1000);
        return new String[size][size];
    }

    public static String[][] newRandomSize2dArrayString(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new String[size][size];
    }

    public static String[][] newRandomSize2dArrayString(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new String[size1][size2];
    }

    // ==================== OBJECT (generic) ====================

    public static Object[] newRandomSize1dArrayObject() {
        int size = random.nextInt(1000);
        return new Object[size];
    }

    public static Object[] newRandomSize1dArrayObject(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new Object[size];
    }

    public static Object[][] newRandomSize2dArrayObject() {
        int size = random.nextInt(1000);
        return new Object[size][size];
    }

    public static Object[][] newRandomSize2dArrayObject(int base, int maxExclusive) {
        int range = maxExclusive - base;
        int size = random.nextInt(range) + base;
        return new Object[size][size];
    }

    public static Object[][] newRandomSize2dArrayObject(int base1, int maxExclusive1, int base2, int maxExclusive2) {
        int size1 = random.nextInt(maxExclusive1 - base1) + base1;
        int size2 = random.nextInt(maxExclusive2 - base2) + base2;
        return new Object[size1][size2];
    }
    
    public static byte[] returnArray(byte[] array) {
    	return array;
    }
    
    public static byte[][] returnArray(byte[][] array) {
    	return array;
    }
    
    public static byte[] returnArrayPopulated(byte[] array) {
    	populate(array);
    	return array;
    }
    
    public static byte[][] returnArrayPopulated(byte[][] array) {
    	populate(array);
    	return array;
    }
}   