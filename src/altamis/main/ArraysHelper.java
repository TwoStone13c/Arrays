package altamis.main;

import java.util.Random;
import java.util.function.IntFunction;
import java.util.Arrays;

public class ArraysHelper {
	public enum Direction {
		RIGHT, LEFT
	}
	static Random random = new Random();

	// ─── Printing ────────────────────────────────────────────────────────────

	private static void printRow(IntFunction<String> fmt, int length) {
		StringBuilder sb = new StringBuilder(length * 16);
		for (int i = 0; i < length; i++) {
			sb.append(fmt.apply(i)).append(' ');
		}
		System.out.println(sb);
	}

	public static void printArray(Object[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-5s", array[i]), array.length);
	}

	public static void printArray(Object[][] array) {
		if (array == null)
			return;
		for (Object[] row : array)
			printRow(i -> String.format("%-5s", row[i]), row.length);
	}

	public static void printArray(byte[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-5d", array[i]), array.length);
	}

	public static void printArray(byte[][] array) {
		if (array == null)
			return;
		for (byte[] row : array)
			printRow(i -> String.format("%-5d", row[i]), row.length);
	}

	public static void printArray(short[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-10d", array[i]), array.length);
	}

	public static void printArray(short[][] array) {
		if (array == null)
			return;
		for (short[] row : array)
			printRow(i -> String.format("%-10d", row[i]), row.length);
	}

	public static void printArray(int[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-15d", array[i]), array.length);
	}

	public static void printArray(int[][] array) {
		if (array == null)
			return;
		for (int[] row : array)
			printRow(i -> String.format("%-15d", row[i]), row.length);
	}

	public static void printArray(long[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-19d", array[i]), array.length);
	}

	public static void printArray(long[][] array) {
		if (array == null)
			return;
		for (long[] row : array)
			printRow(i -> String.format("%-19d", row[i]), row.length);
	}

	public static void printArray(float[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-15f", array[i]), array.length);
	}

	public static void printArray(float[][] array) {
		if (array == null)
			return;
		for (float[] row : array)
			printRow(i -> String.format("%-15f", row[i]), row.length);
	}

	public static void printArray(double[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-20f", array[i]), array.length);
	}

	public static void printArray(double[][] array) {
		if (array == null)
			return;
		for (double[] row : array)
			printRow(i -> String.format("%-20f", row[i]), row.length);
	}

	public static void printArray(char[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-5c", array[i]), array.length);
	}

	public static void printArray(char[][] array) {
		if (array == null)
			return;
		for (char[] row : array)
			printRow(i -> String.format("%-5c", row[i]), row.length);
	}

	public static void printArray(boolean[] array) {
		if (array == null)
			return;
		printRow(i -> String.format("%-5b", array[i]), array.length);
	}

	public static void printArray(boolean[][] array) {
		if (array == null)
			return;
		for (boolean[] row : array)
			printRow(i -> String.format("%-5b", row[i]), row.length);
	}

	// ─── Populate ────────────────────────────────────────────────────────────

	public static void populate(byte[] array) {
		random.nextBytes(array);
	}

	public static void populate(byte[][] array) {
		for (byte[] row : array)
			populate(row);
	}

	public static void populate(byte[] array, byte base, byte maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = (byte) (random.nextInt(range) + base);
	}

	public static void populate(byte[][] array, byte base, byte maxExclusive) {
		for (byte[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(short[] array) {
		for (int i = 0; i < array.length; i++)
			array[i] = (short) random.nextInt();
	}

	public static void populate(short[][] array) {
		for (short[] row : array)
			populate(row);
	}

	public static void populate(short[] array, short base, short maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = (short) (random.nextInt(range) + base);
	}

	public static void populate(short[][] array, short base, short maxExclusive) {
		for (short[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(int[] array) {
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextInt();
	}

	public static void populate(int[][] array) {
		for (int[] row : array)
			populate(row);
	}

	public static void populate(int[] array, int base, int maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextInt(range) + base;
	}

	public static void populate(int[][] array, int base, int maxExclusive) {
		for (int[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(long[] array) {
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextLong();
	}

	public static void populate(long[][] array) {
		for (long[] row : array)
			populate(row);
	}

	public static void populate(long[] array, long base, long maxExclusive) {
		long range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextLong(range) + base;
	}

	public static void populate(long[][] array, long base, long maxExclusive) {
		for (long[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(float[] array) {
		float range = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextFloat(range) + Integer.MIN_VALUE;
	}

	public static void populate(float[][] array) {
		for (float[] row : array)
			populate(row);
	}

	public static void populate(float[] array, float base, float maxExclusive) {
		float range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextFloat(range) + base;
	}

	public static void populate(float[][] array, float base, float maxExclusive) {
		for (float[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(double[] array) {
		double range = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextDouble(range) + Integer.MIN_VALUE;
	}

	public static void populate(double[][] array) {
		for (double[] row : array)
			populate(row);
	}

	public static void populate(double[] array, double base, double maxExclusive) {
		double range = maxExclusive - base;
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextDouble(range) + base;
	}

	public static void populate(double[][] array, double base, double maxExclusive) {
		for (double[] row : array)
			populate(row, base, maxExclusive);
	}

	public static void populate(boolean[] array) {
		for (int i = 0; i < array.length; i++)
			array[i] = random.nextBoolean();
	}

	public static void populate(boolean[][] array) {
		for (boolean[] row : array)
			populate(row);
	}

	public static void populate(char[] array) {
		for (int i = 0; i < array.length; i++)
			array[i] = (char) (random.nextInt(95) + 32);
	}

	public static void populate(char[][] array) {
		for (char[] row : array)
			populate(row);
	}
	
	public static void populate(char[] array, char base, char maxExclusive) {
	    int range = maxExclusive - base;
	    for (int i = 0; i < array.length; i++)
	        array[i] = (char) (random.nextInt(range) + base);
	}

	public static void populate(char[][] array, char base, char maxExclusive) {
	    for (char[] row : array) populate(row, base, maxExclusive);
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

	public static int[] newRandomSize1dArrayInt() {
		return new int[random.nextInt(1000)];
	}

	public static int[] newRandomSize1dArrayInt(int base, int maxExclusive) {
		return new int[random.nextInt(maxExclusive - base) + base];
	}

	public static int[][] newRandomSize2dArrayInt() {
		int size = random.nextInt(1000);
		return new int[size][size];
	}

	public static int[][] newRandomSize2dArrayInt(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		return new int[size][size];
	}

	public static int[][] newRandomSize2dArrayInt(int base1, int maxExclusive1, int base2, int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		return new int[s1][s2];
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

	// ==================== BYTE ====================

	public static byte[] newRandomSize1dArrayBytePopulated() {
		byte[] arr = new byte[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static byte[] newRandomSize1dArrayBytePopulated(int base, int maxExclusive) {
		byte[] arr = new byte[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated() {
		int size = random.nextInt(1000);
		byte[][] arr = new byte[size][size];
		populate(arr);
		return arr;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		byte[][] arr = new byte[size][size];
		populate(arr);
		return arr;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		byte[][] arr = new byte[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== SHORT ====================

	public static short[] newRandomSize1dArrayShortPopulated() {
		short[] arr = new short[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static short[] newRandomSize1dArrayShortPopulated(int base, int maxExclusive) {
		short[] arr = new short[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static short[][] newRandomSize2dArrayShortPopulated() {
		int size = random.nextInt(1000);
		short[][] arr = new short[size][size];
		populate(arr);
		return arr;
	}

	public static short[][] newRandomSize2dArrayShortPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		short[][] arr = new short[size][size];
		populate(arr);
		return arr;
	}

	public static short[][] newRandomSize2dArrayShortPopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		short[][] arr = new short[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== INT ====================

	public static int[] newRandomSize1dArrayIntPopulated() {
		int[] arr = new int[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static int[] newRandomSize1dArrayIntPopulated(int base, int maxExclusive) {
		int[] arr = new int[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static int[][] newRandomSize2dArrayIntPopulated() {
		int size = random.nextInt(1000);
		int[][] arr = new int[size][size];
		populate(arr);
		return arr;
	}

	public static int[][] newRandomSize2dArrayIntPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		int[][] arr = new int[size][size];
		populate(arr);
		return arr;
	}

	public static int[][] newRandomSize2dArrayIntPopulated(int base1, int maxExclusive1, int base2, int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		int[][] arr = new int[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== LONG ====================

	public static long[] newRandomSize1dArrayLongPopulated() {
		long[] arr = new long[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static long[] newRandomSize1dArrayLongPopulated(int base, int maxExclusive) {
		long[] arr = new long[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static long[][] newRandomSize2dArrayLongPopulated() {
		int size = random.nextInt(1000);
		long[][] arr = new long[size][size];
		populate(arr);
		return arr;
	}

	public static long[][] newRandomSize2dArrayLongPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		long[][] arr = new long[size][size];
		populate(arr);
		return arr;
	}

	public static long[][] newRandomSize2dArrayLongPopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		long[][] arr = new long[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== FLOAT ====================

	public static float[] newRandomSize1dArrayFloatPopulated() {
		float[] arr = new float[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static float[] newRandomSize1dArrayFloatPopulated(int base, int maxExclusive) {
		float[] arr = new float[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated() {
		int size = random.nextInt(1000);
		float[][] arr = new float[size][size];
		populate(arr);
		return arr;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		float[][] arr = new float[size][size];
		populate(arr);
		return arr;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		float[][] arr = new float[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== DOUBLE ====================

	public static double[] newRandomSize1dArrayDoublePopulated() {
		double[] arr = new double[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static double[] newRandomSize1dArrayDoublePopulated(int base, int maxExclusive) {
		double[] arr = new double[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated() {
		int size = random.nextInt(1000);
		double[][] arr = new double[size][size];
		populate(arr);
		return arr;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		double[][] arr = new double[size][size];
		populate(arr);
		return arr;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		double[][] arr = new double[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== CHAR ====================

	public static char[] newRandomSize1dArrayCharPopulated() {
		char[] arr = new char[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static char[] newRandomSize1dArrayCharPopulated(int base, int maxExclusive) {
		char[] arr = new char[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static char[][] newRandomSize2dArrayCharPopulated() {
		int size = random.nextInt(1000);
		char[][] arr = new char[size][size];
		populate(arr);
		return arr;
	}

	public static char[][] newRandomSize2dArrayCharPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		char[][] arr = new char[size][size];
		populate(arr);
		return arr;
	}

	public static char[][] newRandomSize2dArrayCharPopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		char[][] arr = new char[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== BOOLEAN ====================

	public static boolean[] newRandomSize1dArrayBooleanPopulated() {
		boolean[] arr = new boolean[random.nextInt(1000)];
		populate(arr);
		return arr;
	}

	public static boolean[] newRandomSize1dArrayBooleanPopulated(int base, int maxExclusive) {
		boolean[] arr = new boolean[random.nextInt(maxExclusive - base) + base];
		populate(arr);
		return arr;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated() {
		int size = random.nextInt(1000);
		boolean[][] arr = new boolean[size][size];
		populate(arr);
		return arr;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int base, int maxExclusive) {
		int size = random.nextInt(maxExclusive - base) + base;
		boolean[][] arr = new boolean[size][size];
		populate(arr);
		return arr;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int base1, int maxExclusive1, int base2,
			int maxExclusive2) {
		int s1 = random.nextInt(maxExclusive1 - base1) + base1;
		int s2 = random.nextInt(maxExclusive2 - base2) + base2;
		boolean[][] arr = new boolean[s1][s2];
		populate(arr);
		return arr;
	}

	// ==================== BYTE ====================

	public static byte[] returnArray(byte[] array) {
		return array;
	}

	public static byte[][] returnArray(byte[][] array) {
		return array;
	}

	public static byte[] returnArrayPopulated(byte[] array) {
		byte[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static byte[][] returnArrayPopulated(byte[][] array) {
		byte[][] copy = new byte[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== SHORT ====================

	public static short[] returnArray(short[] array) {
		return array;
	}

	public static short[][] returnArray(short[][] array) {
		return array;
	}

	public static short[] returnArrayPopulated(short[] array) {
		short[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static short[][] returnArrayPopulated(short[][] array) {
		short[][] copy = new short[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== INT ====================

	public static int[] returnArray(int[] array) {
		return array;
	}

	public static int[][] returnArray(int[][] array) {
		return array;
	}

	public static int[] returnArrayPopulated(int[] array) {
		int[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static int[][] returnArrayPopulated(int[][] array) {
		int[][] copy = new int[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== LONG ====================

	public static long[] returnArray(long[] array) {
		return array;
	}

	public static long[][] returnArray(long[][] array) {
		return array;
	}

	public static long[] returnArrayPopulated(long[] array) {
		long[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static long[][] returnArrayPopulated(long[][] array) {
		long[][] copy = new long[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== FLOAT ====================

	public static float[] returnArray(float[] array) {
		return array;
	}

	public static float[][] returnArray(float[][] array) {
		return array;
	}

	public static float[] returnArrayPopulated(float[] array) {
		float[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static float[][] returnArrayPopulated(float[][] array) {
		float[][] copy = new float[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== DOUBLE ====================

	public static double[] returnArray(double[] array) {
		return array;
	}

	public static double[][] returnArray(double[][] array) {
		return array;
	}

	public static double[] returnArrayPopulated(double[] array) {
		double[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static double[][] returnArrayPopulated(double[][] array) {
		double[][] copy = new double[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== CHAR ====================

	public static char[] returnArray(char[] array) {
		return array;
	}

	public static char[][] returnArray(char[][] array) {
		return array;
	}

	public static char[] returnArrayPopulated(char[] array) {
		char[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static char[][] returnArrayPopulated(char[][] array) {
		char[][] copy = new char[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== BOOLEAN ====================

	public static boolean[] returnArray(boolean[] array) {
		return array;
	}

	public static boolean[][] returnArray(boolean[][] array) {
		return array;
	}

	public static boolean[] returnArrayPopulated(boolean[] array) {
		boolean[] copy = Arrays.copyOf(array, array.length);
		populate(copy);
		return copy;
	}

	public static boolean[][] returnArrayPopulated(boolean[][] array) {
		boolean[][] copy = new boolean[array.length][];
		for (int i = 0; i < array.length; i++) {
			copy[i] = Arrays.copyOf(array[i], array[i].length);
		}
		populate(copy);
		return copy;
	}

	// ==================== BYTE ====================

	public static byte[] newArrayByte(int size) {
		return new byte[size];
	}

	public static byte[][] newArrayByte(int size1, int size2) {
		return new byte[size1][size2];
	}

	public static byte[] newArrayPopulatedByte(int size) {
		return returnArrayPopulated(new byte[size]);
	}

	public static byte[][] newArrayPopulatedByte(int size1, int size2) {
		return returnArrayPopulated(new byte[size1][size2]);
	}

	// ==================== SHORT ====================

	public static short[] newArrayShort(int size) {
		return new short[size];
	}

	public static short[][] newArrayShort(int size1, int size2) {
		return new short[size1][size2];
	}

	public static short[] newArrayPopulatedShort(int size) {
		return returnArrayPopulated(new short[size]);
	}

	public static short[][] newArrayPopulatedShort(int size1, int size2) {
		return returnArrayPopulated(new short[size1][size2]);
	}

	// ==================== INT ====================

	public static int[] newArrayInt(int size) {
		return new int[size];
	}

	public static int[][] newArrayInt(int size1, int size2) {
		return new int[size1][size2];
	}

	public static int[] newArrayPopulatedInt(int size) {
		return returnArrayPopulated(new int[size]);
	}

	public static int[][] newArrayPopulatedInt(int size1, int size2) {
		return returnArrayPopulated(new int[size1][size2]);
	}

	// ==================== LONG ====================

	public static long[] newArrayLong(int size) {
		return new long[size];
	}

	public static long[][] newArrayLong(int size1, int size2) {
		return new long[size1][size2];
	}

	public static long[] newArrayPopulatedLong(int size) {
		return returnArrayPopulated(new long[size]);
	}

	public static long[][] newArrayPopulatedLong(int size1, int size2) {
		return returnArrayPopulated(new long[size1][size2]);
	}

	// ==================== FLOAT ====================

	public static float[] newArrayFloat(int size) {
		return new float[size];
	}

	public static float[][] newArrayFloat(int size1, int size2) {
		return new float[size1][size2];
	}

	public static float[] newArrayPopulatedFloat(int size) {
		return returnArrayPopulated(new float[size]);
	}

	public static float[][] newArrayPopulatedFloat(int size1, int size2) {
		return returnArrayPopulated(new float[size1][size2]);
	}

	// ==================== DOUBLE ====================

	public static double[] newArrayDouble(int size) {
		return new double[size];
	}

	public static double[][] newArrayDouble(int size1, int size2) {
		return new double[size1][size2];
	}

	public static double[] newArrayPopulatedDouble(int size) {
		return returnArrayPopulated(new double[size]);
	}

	public static double[][] newArrayPopulatedDouble(int size1, int size2) {
		return returnArrayPopulated(new double[size1][size2]);
	}

	// ==================== CHAR ====================

	public static char[] newArrayChar(int size) {
		return new char[size];
	}

	public static char[][] newArrayChar(int size1, int size2) {
		return new char[size1][size2];
	}

	public static char[] newArrayPopulatedChar(int size) {
		return returnArrayPopulated(new char[size]);
	}

	public static char[][] newArrayPopulatedChar(int size1, int size2) {
		return returnArrayPopulated(new char[size1][size2]);
	}

	// ==================== BOOLEAN ====================

	public static boolean[] newArrayBoolean(int size) {
		return new boolean[size];
	}

	public static boolean[][] newArrayBoolean(int size1, int size2) {
		return new boolean[size1][size2];
	}

	public static boolean[] newArrayPopulatedBoolean(int size) {
		return returnArrayPopulated(new boolean[size]);
	}

	public static boolean[][] newArrayPopulatedBoolean(int size1, int size2) {
		return returnArrayPopulated(new boolean[size1][size2]);
	}

	// ==================== STRING ====================

	public static String[] newArrayString(int size) {
		return new String[size];
	}

	public static String[][] newArrayString(int size1, int size2) {
		return new String[size1][size2];
	}

	// ==================== OBJECT ====================

	public static Object[] newArrayObject(int size) {
		return new Object[size];
	}

	public static Object[][] newArrayObject(int size1, int size2) {
		return new Object[size1][size2];
	}

	// ==================== BYTE ====================

	public static String toString(byte[] array) {
		StringBuilder sb = new StringBuilder(array.length * 6);
		for (byte value : array) {
			sb.append(String.format("%-5d ", value));
		}
		return sb.toString();
	}

	public static String toString(byte[][] array) {
		StringBuilder sb = new StringBuilder();
		for (byte[] values : array) {
			for (byte value : values) {
				sb.append(String.format("%-5d ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== SHORT ====================

	public static String toString(short[] array) {
		StringBuilder sb = new StringBuilder(array.length * 6);
		for (short value : array) {
			sb.append(String.format("%-5d ", value));
		}
		return sb.toString();
	}

	public static String toString(short[][] array) {
		StringBuilder sb = new StringBuilder();
		for (short[] values : array) {
			for (short value : values) {
				sb.append(String.format("%-5d ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== INT ====================

	public static String toString(int[] array) {
		StringBuilder sb = new StringBuilder(array.length * 6);
		for (int value : array) {
			sb.append(String.format("%-5d ", value));
		}
		return sb.toString();
	}

	public static String toString(int[][] array) {
		StringBuilder sb = new StringBuilder();
		for (int[] values : array) {
			for (int value : values) {
				sb.append(String.format("%-5d ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== LONG ====================

	public static String toString(long[] array) {
		StringBuilder sb = new StringBuilder(array.length * 20);
		for (long value : array) {
			sb.append(String.format("%-19d ", value));
		}
		return sb.toString();
	}

	public static String toString(long[][] array) {
		StringBuilder sb = new StringBuilder();
		for (long[] values : array) {
			for (long value : values) {
				sb.append(String.format("%-19d ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== FLOAT ====================

	public static String toString(float[] array) {
		StringBuilder sb = new StringBuilder(array.length * 16);
		for (float value : array) {
			sb.append(String.format("%-15f ", value));
		}
		return sb.toString();
	}

	public static String toString(float[][] array) {
		StringBuilder sb = new StringBuilder();
		for (float[] values : array) {
			for (float value : values) {
				sb.append(String.format("%-15f ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== DOUBLE ====================

	public static String toString(double[] array) {
		StringBuilder sb = new StringBuilder(array.length * 21);
		for (double value : array) {
			sb.append(String.format("%-20f ", value));
		}
		return sb.toString();
	}

	public static String toString(double[][] array) {
		StringBuilder sb = new StringBuilder();
		for (double[] values : array) {
			for (double value : values) {
				sb.append(String.format("%-20f ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== CHAR ====================

	public static String toString(char[] array) {
		StringBuilder sb = new StringBuilder(array.length * 2);
		for (char value : array) {
			sb.append(value).append(' ');
		}
		return sb.toString();
	}

	public static String toString(char[][] array) {
		StringBuilder sb = new StringBuilder();
		for (char[] values : array) {
			for (char value : values) {
				sb.append(value).append(' ');
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== BOOLEAN ====================

	public static String toString(boolean[] array) {
		StringBuilder sb = new StringBuilder(array.length * 6);
		for (boolean value : array) {
			sb.append(String.format("%-5s ", value));
		}
		return sb.toString();
	}

	public static String toString(boolean[][] array) {
		StringBuilder sb = new StringBuilder();
		for (boolean[] values : array) {
			for (boolean value : values) {
				sb.append(String.format("%-5s ", value));
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== STRING ====================

	public static String toString(String[] array) {
		StringBuilder sb = new StringBuilder();
		for (String value : array) {
			sb.append(value).append(' ');
		}
		return sb.toString();
	}

	public static String toString(String[][] array) {
		StringBuilder sb = new StringBuilder();
		for (String[] values : array) {
			for (String value : values) {
				sb.append(value).append(' ');
			}
			sb.append('\n');
		}
		return sb.toString();
	}

	// ==================== OBJECT ====================

	public static String toString(Object[] array) {
		StringBuilder sb = new StringBuilder();
		for (Object value : array) {
			sb.append(value).append(' ');
		}
		return sb.toString();
	}

	public static String toString(Object[][] array) {
		StringBuilder sb = new StringBuilder();
		for (Object[] values : array) {
			for (Object value : values) {
				sb.append(value).append(' ');
			}
			sb.append('\n');
		}
		return sb.toString();
	}
	
	// ==================== BYTE ====================

	public static void swap(byte[] array, int first, int second) {
	    byte tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== SHORT ====================

	public static void swap(short[] array, int first, int second) {
	    short tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== INT ====================

	public static void swap(int[] array, int first, int second) {
	    int tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== LONG ====================

	public static void swap(long[] array, int first, int second) {
	    long tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== FLOAT ====================

	public static void swap(float[] array, int first, int second) {
	    float tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== DOUBLE ====================

	public static void swap(double[] array, int first, int second) {
	    double tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== CHAR ====================

	public static void swap(char[] array, int first, int second) {
	    char tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== BOOLEAN ====================

	public static void swap(boolean[] array, int first, int second) {
	    boolean tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== STRING ====================

	public static void swap(String[] array, int first, int second) {
	    String tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}

	// ==================== OBJECT ====================

	public static void swap(Object[] array, int first, int second) {
	    Object tmp = array[first];
	    array[first] = array[second];
	    array[second] = tmp;
	}
	
	public static void reverse(byte[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(byte[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(byte[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}
	
	// ==================== SHORT ====================

	public static void reverse(short[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(short[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(short[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== INT ====================

	public static void reverse(int[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(int[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(int[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== LONG ====================

	public static void reverse(long[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(long[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(long[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== FLOAT ====================

	public static void reverse(float[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(float[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(float[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== DOUBLE ====================

	public static void reverse(double[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(double[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(double[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== CHAR ====================

	public static void reverse(char[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(char[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(char[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== BOOLEAN ====================

	public static void reverse(boolean[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(boolean[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(boolean[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== STRING ====================

	public static void reverse(String[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(String[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(String[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}

	// ==================== OBJECT ====================

	public static void reverse(Object[] array, int start, int end) {
	    while (start < end) {
	        swap(array, start, end);
	        start++;
	        end--;
	    }
	}

	public static void reverseV2(Object[] array, int start, int end) {
	    for (int i = 0; i < ((end - start) / 2); ++i) {
	        swap(array, i + start, end - i);
	    }
	}

	public static void reverseRecursive(Object[] array, int start, int end) {
	    if (start < end) {
	        swap(array, start, end);
	        reverseRecursive(array, ++start, --end);
	    }
	}
	
	// ==================== BYTE ====================

	public static int findFirst(byte[] array, byte searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(byte[] array, byte searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(byte[][] array, byte searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(byte[][] array, byte searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== SHORT ====================

	public static int findFirst(short[] array, short searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(short[] array, short searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(short[][] array, short searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(short[][] array, short searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== INT ====================

	public static int findFirst(int[] array, int searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(int[] array, int searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(int[][] array, int searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(int[][] array, int searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== LONG ====================

	public static int findFirst(long[] array, long searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(long[] array, long searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(long[][] array, long searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(long[][] array, long searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== FLOAT ====================

	public static int findFirst(float[] array, float searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(float[] array, float searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(float[][] array, float searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(float[][] array, float searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== DOUBLE ====================

	public static int findFirst(double[] array, double searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(double[] array, double searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(double[][] array, double searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(double[][] array, double searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== CHAR ====================

	public static int findFirst(char[] array, char searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(char[] array, char searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(char[][] array, char searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(char[][] array, char searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== BOOLEAN ====================

	public static int findFirst(boolean[] array, boolean searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i] == searchFor)
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(boolean[] array, boolean searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i] == searchFor)
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(boolean[][] array, boolean searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(boolean[][] array, boolean searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j] == searchFor)
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== STRING ====================

	public static int findFirst(String[] array, String searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i].equals(searchFor))
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(String[] array, String searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i].equals(searchFor))
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i].equals(searchFor))
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(String[][] array, String searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(String[][] array, String searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j].equals(searchFor))
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j].equals(searchFor))
	                result[idx++] = new int[]{i, j};
	    return result;
	}

	// ==================== OBJECT ====================

	public static int findFirst(Object[] array, Object searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        if (array[i].equals(searchFor))
	            return i;
	    }
	    return -1;
	}

	public static int[] findAll(Object[] array, Object searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i].equals(searchFor))
	            count++;
	    int[] result = new int[count];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        if (array[i].equals(searchFor))
	            result[idx++] = i;
	    return result;
	}

	public static int[] findFirst(Object[][] array, Object searchFor) {
	    for (int i = 0; i < array.length; i++) {
	        int a = findFirst(array[i], searchFor);
	        if (a != -1)
	            return new int[]{i, a};
	    }
	    return new int[]{-1, -1};
	}

	public static int[][] findAll(Object[][] array, Object searchFor) {
	    int count = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j].equals(searchFor))
	                count++;
	    int[][] result = new int[count][];
	    int idx = 0;
	    for (int i = 0; i < array.length; i++)
	        for (int j = 0; j < array[i].length; j++)
	            if (array[i][j].equals(searchFor))
	                result[idx++] = new int[]{i, j};
	    return result;
	}
	
	public static boolean isOnBoard(byte[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(byte[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(short[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(short[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(int[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(int[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(long[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(long[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(float[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(float[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(double[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(double[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(char[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(char[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(boolean[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(boolean[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(String[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(String[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static boolean isOnBoard(Object[] array, int posX) {
		return posX >= 0 &&
				posX < array.length;
	}
	
	public static boolean isOnBoard(Object[][] array, int posX, int posY) {
		return posX >= 0 && posY >= 0 &&
				posX < array[0].length && posY < array.length;
	}
	
	public static void floodFill(char[][] array, int x, int y) {
		if (x < 0 || y < 0 || y >= array.length || x >= array[y].length)
			return;
		
		if (array[y][x] == ' ') {
			array[y][x] = '*';
			
			floodFill(array, x, y - 1);
			floodFill(array, x + 1, y);
			floodFill(array, x, y + 1);
			floodFill(array, x - 1, y);
		}
	}
	
	public static void shuffle(byte[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(byte[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(short[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(short[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(int[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(int[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(long[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(long[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(float[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(float[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(double[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(double[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(char[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(char[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(boolean[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(boolean[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(String[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(String[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(Object[] array) {
		int maxShuffle = Math.max(10, array.length / 10);
		
		for (int run = 0; run < maxShuffle; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(Object[] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(byte[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(short[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(int[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(long[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(float[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(double[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(String[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(Object[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(char[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static void shuffle(boolean[][] array, int times) {
		for (int run = 0; run < times; run++) {
			swap(array, random.nextInt(array.length), random.nextInt(array.length));
		}
	}
	
	public static byte[] concatArray(byte[] array1, byte[] array2) {
		int pos = 0;
		byte[] array3 = new byte[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static short[] concatArray(short[] array1, short[] array2) {
		int pos = 0;
		short[] array3 = new short[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static int[] concatArray(int[] array1, int[] array2) {
		int pos = 0;
		int[] array3 = new int[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static long[] concatArray(long[] array1, long[] array2) {
		int pos = 0;
		long[] array3 = new long[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static float[] concatArray(float[] array1, float[] array2) {
		int pos = 0;
		float[] array3 = new float[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static double[] concatArray(double[] array1, double[] array2) {
		int pos = 0;
		double[] array3 = new double[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static char[] concatArray(char[] array1, char[] array2) {
		int pos = 0;
		char[] array3 = new char[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static boolean[] concatArray(boolean[] array1, boolean[] array2) {
		int pos = 0;
		boolean[] array3 = new boolean[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static String[] concatArray(String[] array1, String[] array2) {
		int pos = 0;
		String[] array3 = new String[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static Object[] concatArray(Object[] array1, Object[] array2) {
		int pos = 0;
		Object[] array3 = new Object[array1.length + array2.length];
		for (int i = 0; i < array1.length; i++) {
			array3[pos] = array1[i];
			pos++;
		}
		
		for (int i = 0; i < array2.length; i++) {
			array3[pos] = array2[i];
			pos++;
		}
		
		return array3;
	}
	
	public static void rotate(byte[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			byte temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			byte temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(byte[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(short[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			short temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			short temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(short[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(int[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			int temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			int temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(int[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(long[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			long temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			long temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(long[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(float[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			float temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			float temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(float[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(double[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			double temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			double temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(double[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(char[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			char temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			char temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(char[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(boolean[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			boolean temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			boolean temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(boolean[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(String[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			String temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			String temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(String[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
	
	public static void rotate(Object[] array, Direction direction) {
		if (direction == Direction.RIGHT) {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			Object temp = array[endPos];
			
			for (int i = endPos; i < 0; i--)
				array[i] = array[i - 1];
			
			array[0] = temp;
		} else {
			if (array.length < 2)
				return;
			
			int endPos = array.length - 1;
			Object temp = array[endPos];
			
			for (int i = 0; i < endPos; i--)
				array[i] = array[i + 1];
			
			array[0] = temp;
		}
	}
	
	public static void rotate(Object[] array, int nTimes, Direction direction) {
		for (int i = 0; i < nTimes % array.length; i++)
			rotate(array, direction);
	}
}