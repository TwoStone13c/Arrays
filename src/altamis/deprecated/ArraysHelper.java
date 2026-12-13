package altamis.deprecated;

import java.util.Random;
import java.util.function.IntFunction;
import java.util.Arrays;

/**
 * Original array utility API.
 *
 * @deprecated Use {@link altamis.main.ArraysHelper} or the focused utilities in
 *             {@code altamis.main} instead.
 */
@Deprecated
public class ArraysHelper {

	static Random random = new Random();

	// ─── Printing ────────────────────────────────────────────────────────────
	private static void printRow(IntFunction<String> fmt, int length) {
		StringBuilder sb = new StringBuilder(length * 16);
		for (int i = 0; i < length; i++)
			sb.append(fmt.apply(i)).append(' ');
		System.out.println(sb);
	}

	public static void printArray(Object[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5s", a[i]), a.length);
	}

	public static void printArray(Object[][] a) {
		if (a == null)
			return;
		for (Object[] r : a)
			printRow(i -> String.format("%-5s", r[i]), r.length);
	}

	public static void printArray(byte[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5d", a[i]), a.length);
	}

	public static void printArray(byte[][] a) {
		if (a == null)
			return;
		for (byte[] r : a)
			printRow(i -> String.format("%-5d", r[i]), r.length);
	}

	public static void printArray(short[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-10d", a[i]), a.length);
	}

	public static void printArray(short[][] a) {
		if (a == null)
			return;
		for (short[] r : a)
			printRow(i -> String.format("%-10d", r[i]), r.length);
	}

	public static void printArray(int[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-15d", a[i]), a.length);
	}

	public static void printArray(int[][] a) {
		if (a == null)
			return;
		for (int[] r : a)
			printRow(i -> String.format("%-15d", r[i]), r.length);
	}

	public static void printArray(long[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-19d", a[i]), a.length);
	}

	public static void printArray(long[][] a) {
		if (a == null)
			return;
		for (long[] r : a)
			printRow(i -> String.format("%-19d", r[i]), r.length);
	}

	public static void printArray(float[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-15f", a[i]), a.length);
	}

	public static void printArray(float[][] a) {
		if (a == null)
			return;
		for (float[] r : a)
			printRow(i -> String.format("%-15f", r[i]), r.length);
	}

	public static void printArray(double[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-20f", a[i]), a.length);
	}

	public static void printArray(double[][] a) {
		if (a == null)
			return;
		for (double[] r : a)
			printRow(i -> String.format("%-20f", r[i]), r.length);
	}

	public static void printArray(char[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5c", a[i]), a.length);
	}

	public static void printArray(char[][] a) {
		if (a == null)
			return;
		for (char[] r : a)
			printRow(i -> String.format("%-5c", r[i]), r.length);
	}

	public static void printArray(boolean[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5b", a[i]), a.length);
	}

	public static void printArray(boolean[][] a) {
		if (a == null)
			return;
		for (boolean[] r : a)
			printRow(i -> String.format("%-5b", r[i]), r.length);
	}

	// ─── Populate ────────────────────────────────────────────────────────────
	public static void populate(byte[] a) {
		random.nextBytes(a);
	}

	public static void populate(byte[][] a) {
		for (byte[] r : a)
			populate(r);
	}

	public static void populate(byte[] a, byte b, byte m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (byte) (random.nextInt(r) + b);
	}

	public static void populate(byte[][] a, byte b, byte m) {
		for (byte[] r : a)
			populate(r, b, m);
	}

	public static void populate(short[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = (short) random.nextInt();
	}

	public static void populate(short[][] a) {
		for (short[] r : a)
			populate(r);
	}

	public static void populate(short[] a, short b, short m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (short) (random.nextInt(r) + b);
	}

	public static void populate(short[][] a, short b, short m) {
		for (short[] r : a)
			populate(r, b, m);
	}

	public static void populate(int[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextInt();
	}

	public static void populate(int[][] a) {
		for (int[] r : a)
			populate(r);
	}

	public static void populate(int[] a, int b, int m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextInt(r) + b;
	}

	public static void populate(int[][] a, int b, int m) {
		for (int[] r : a)
			populate(r, b, m);
	}

	public static void populate(long[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextLong();
	}

	public static void populate(long[][] a) {
		for (long[] r : a)
			populate(r);
	}

	public static void populate(long[] a, long b, long m) {
		long r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextLong(r) + b;
	}

	public static void populate(long[][] a, long b, long m) {
		for (long[] r : a)
			populate(r, b, m);
	}

	public static void populate(float[] a) {
		float r = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextFloat(r) + Integer.MIN_VALUE;
	}

	public static void populate(float[][] a) {
		for (float[] r : a)
			populate(r);
	}

	public static void populate(float[] a, float b, float m) {
		float r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextFloat(r) + b;
	}

	public static void populate(float[][] a, float b, float m) {
		for (float[] r : a)
			populate(r, b, m);
	}

	public static void populate(double[] a) {
		double r = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextDouble(r) + Integer.MIN_VALUE;
	}

	public static void populate(double[][] a) {
		for (double[] r : a)
			populate(r);
	}

	public static void populate(double[] a, double b, double m) {
		double r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextDouble(r) + b;
	}

	public static void populate(double[][] a, double b, double m) {
		for (double[] r : a)
			populate(r, b, m);
	}

	public static void populate(boolean[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextBoolean();
	}

	public static void populate(boolean[][] a) {
		for (boolean[] r : a)
			populate(r);
	}

	public static void populate(char[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = (char) (random.nextInt(95) + 32);
	}

	public static void populate(char[][] a) {
		for (char[] r : a)
			populate(r);
	}

	public static void populate(char[] a, char b, char m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (char) (random.nextInt(r) + b);
	}

	public static void populate(char[][] a, char b, char m) {
		for (char[] r : a)
			populate(r, b, m);
	}

	// ─── Random Size (empty) ─────────────────────────────────────────────────
	public static byte[] newRandomSize1dArrayByte() {
		return new byte[random.nextInt(1000)];
	}

	public static byte[] newRandomSize1dArrayByte(int b, int m) {
		return new byte[random.nextInt(m - b) + b];
	}

	public static byte[][] newRandomSize2dArrayByte() {
		int s = random.nextInt(1000);
		return new byte[s][s];
	}

	public static byte[][] newRandomSize2dArrayByte(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new byte[s][s];
	}

	public static byte[][] newRandomSize2dArrayByte(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new byte[s1][s2];
	}

	public static short[] newRandomSize1dArrayShort() {
		return new short[random.nextInt(1000)];
	}

	public static short[] newRandomSize1dArrayShort(int b, int m) {
		return new short[random.nextInt(m - b) + b];
	}

	public static short[][] newRandomSize2dArrayShort() {
		int s = random.nextInt(1000);
		return new short[s][s];
	}

	public static short[][] newRandomSize2dArrayShort(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new short[s][s];
	}

	public static short[][] newRandomSize2dArrayShort(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new short[s1][s2];
	}

	public static int[] newRandomSize1dArrayInt() {
		return new int[random.nextInt(1000)];
	}

	public static int[] newRandomSize1dArrayInt(int b, int m) {
		return new int[random.nextInt(m - b) + b];
	}

	public static int[][] newRandomSize2dArrayInt() {
		int s = random.nextInt(1000);
		return new int[s][s];
	}

	public static int[][] newRandomSize2dArrayInt(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new int[s][s];
	}

	public static int[][] newRandomSize2dArrayInt(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new int[s1][s2];
	}

	public static long[] newRandomSize1dArrayLong() {
		return new long[random.nextInt(1000)];
	}

	public static long[] newRandomSize1dArrayLong(int b, int m) {
		return new long[random.nextInt(m - b) + b];
	}

	public static long[][] newRandomSize2dArrayLong() {
		int s = random.nextInt(1000);
		return new long[s][s];
	}

	public static long[][] newRandomSize2dArrayLong(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new long[s][s];
	}

	public static long[][] newRandomSize2dArrayLong(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new long[s1][s2];
	}

	public static float[] newRandomSize1dArrayFloat() {
		return new float[random.nextInt(1000)];
	}

	public static float[] newRandomSize1dArrayFloat(int b, int m) {
		return new float[random.nextInt(m - b) + b];
	}

	public static float[][] newRandomSize2dArrayFloat() {
		int s = random.nextInt(1000);
		return new float[s][s];
	}

	public static float[][] newRandomSize2dArrayFloat(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new float[s][s];
	}

	public static float[][] newRandomSize2dArrayFloat(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new float[s1][s2];
	}

	public static double[] newRandomSize1dArrayDouble() {
		return new double[random.nextInt(1000)];
	}

	public static double[] newRandomSize1dArrayDouble(int b, int m) {
		return new double[random.nextInt(m - b) + b];
	}

	public static double[][] newRandomSize2dArrayDouble() {
		int s = random.nextInt(1000);
		return new double[s][s];
	}

	public static double[][] newRandomSize2dArrayDouble(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new double[s][s];
	}

	public static double[][] newRandomSize2dArrayDouble(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new double[s1][s2];
	}

	public static char[] newRandomSize1dArrayChar() {
		return new char[random.nextInt(1000)];
	}

	public static char[] newRandomSize1dArrayChar(int b, int m) {
		return new char[random.nextInt(m - b) + b];
	}

	public static char[][] newRandomSize2dArrayChar() {
		int s = random.nextInt(1000);
		return new char[s][s];
	}

	public static char[][] newRandomSize2dArrayChar(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new char[s][s];
	}

	public static char[][] newRandomSize2dArrayChar(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new char[s1][s2];
	}

	public static boolean[] newRandomSize1dArrayBoolean() {
		return new boolean[random.nextInt(1000)];
	}

	public static boolean[] newRandomSize1dArrayBoolean(int b, int m) {
		return new boolean[random.nextInt(m - b) + b];
	}

	public static boolean[][] newRandomSize2dArrayBoolean() {
		int s = random.nextInt(1000);
		return new boolean[s][s];
	}

	public static boolean[][] newRandomSize2dArrayBoolean(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new boolean[s][s];
	}

	public static boolean[][] newRandomSize2dArrayBoolean(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new boolean[s1][s2];
	}

	public static String[] newRandomSize1dArrayString() {
		return new String[random.nextInt(1000)];
	}

	public static String[] newRandomSize1dArrayString(int b, int m) {
		return new String[random.nextInt(m - b) + b];
	}

	public static String[][] newRandomSize2dArrayString() {
		int s = random.nextInt(1000);
		return new String[s][s];
	}

	public static String[][] newRandomSize2dArrayString(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new String[s][s];
	}

	public static String[][] newRandomSize2dArrayString(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new String[s1][s2];
	}

	public static Object[] newRandomSize1dArrayObject() {
		return new Object[random.nextInt(1000)];
	}

	public static Object[] newRandomSize1dArrayObject(int b, int m) {
		return new Object[random.nextInt(m - b) + b];
	}

	public static Object[][] newRandomSize2dArrayObject() {
		int s = random.nextInt(1000);
		return new Object[s][s];
	}

	public static Object[][] newRandomSize2dArrayObject(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new Object[s][s];
	}

	public static Object[][] newRandomSize2dArrayObject(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new Object[s1][s2];
	}

	// ─── Random Size (populated) ─────────────────────────────────────────────
	public static byte[] newRandomSize1dArrayBytePopulated() {
		byte[] a = new byte[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static byte[] newRandomSize1dArrayBytePopulated(int b, int m) {
		byte[] a = new byte[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated() {
		int s = random.nextInt(1000);
		byte[][] a = new byte[s][s];
		populate(a);
		return a;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		byte[][] a = new byte[s][s];
		populate(a);
		return a;
	}

	public static byte[][] newRandomSize2dArrayBytePopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		byte[][] a = new byte[s1][s2];
		populate(a);
		return a;
	}

	public static short[] newRandomSize1dArrayShortPopulated() {
		short[] a = new short[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static short[] newRandomSize1dArrayShortPopulated(int b, int m) {
		short[] a = new short[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static short[][] newRandomSize2dArrayShortPopulated() {
		int s = random.nextInt(1000);
		short[][] a = new short[s][s];
		populate(a);
		return a;
	}

	public static short[][] newRandomSize2dArrayShortPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		short[][] a = new short[s][s];
		populate(a);
		return a;
	}

	public static short[][] newRandomSize2dArrayShortPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		short[][] a = new short[s1][s2];
		populate(a);
		return a;
	}

	public static int[] newRandomSize1dArrayIntPopulated() {
		int[] a = new int[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static int[] newRandomSize1dArrayIntPopulated(int b, int m) {
		int[] a = new int[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static int[][] newRandomSize2dArrayIntPopulated() {
		int s = random.nextInt(1000);
		int[][] a = new int[s][s];
		populate(a);
		return a;
	}

	public static int[][] newRandomSize2dArrayIntPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		int[][] a = new int[s][s];
		populate(a);
		return a;
	}

	public static int[][] newRandomSize2dArrayIntPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		int[][] a = new int[s1][s2];
		populate(a);
		return a;
	}

	public static long[] newRandomSize1dArrayLongPopulated() {
		long[] a = new long[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static long[] newRandomSize1dArrayLongPopulated(int b, int m) {
		long[] a = new long[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static long[][] newRandomSize2dArrayLongPopulated() {
		int s = random.nextInt(1000);
		long[][] a = new long[s][s];
		populate(a);
		return a;
	}

	public static long[][] newRandomSize2dArrayLongPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		long[][] a = new long[s][s];
		populate(a);
		return a;
	}

	public static long[][] newRandomSize2dArrayLongPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		long[][] a = new long[s1][s2];
		populate(a);
		return a;
	}

	public static float[] newRandomSize1dArrayFloatPopulated() {
		float[] a = new float[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static float[] newRandomSize1dArrayFloatPopulated(int b, int m) {
		float[] a = new float[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated() {
		int s = random.nextInt(1000);
		float[][] a = new float[s][s];
		populate(a);
		return a;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		float[][] a = new float[s][s];
		populate(a);
		return a;
	}

	public static float[][] newRandomSize2dArrayFloatPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		float[][] a = new float[s1][s2];
		populate(a);
		return a;
	}

	public static double[] newRandomSize1dArrayDoublePopulated() {
		double[] a = new double[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static double[] newRandomSize1dArrayDoublePopulated(int b, int m) {
		double[] a = new double[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated() {
		int s = random.nextInt(1000);
		double[][] a = new double[s][s];
		populate(a);
		return a;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		double[][] a = new double[s][s];
		populate(a);
		return a;
	}

	public static double[][] newRandomSize2dArrayDoublePopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		double[][] a = new double[s1][s2];
		populate(a);
		return a;
	}

	public static char[] newRandomSize1dArrayCharPopulated() {
		char[] a = new char[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static char[] newRandomSize1dArrayCharPopulated(int b, int m) {
		char[] a = new char[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static char[][] newRandomSize2dArrayCharPopulated() {
		int s = random.nextInt(1000);
		char[][] a = new char[s][s];
		populate(a);
		return a;
	}

	public static char[][] newRandomSize2dArrayCharPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		char[][] a = new char[s][s];
		populate(a);
		return a;
	}

	public static char[][] newRandomSize2dArrayCharPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		char[][] a = new char[s1][s2];
		populate(a);
		return a;
	}

	public static boolean[] newRandomSize1dArrayBooleanPopulated() {
		boolean[] a = new boolean[random.nextInt(1000)];
		populate(a);
		return a;
	}

	public static boolean[] newRandomSize1dArrayBooleanPopulated(int b, int m) {
		boolean[] a = new boolean[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated() {
		int s = random.nextInt(1000);
		boolean[][] a = new boolean[s][s];
		populate(a);
		return a;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		boolean[][] a = new boolean[s][s];
		populate(a);
		return a;
	}

	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		boolean[][] a = new boolean[s1][s2];
		populate(a);
		return a;
	}

	// ─── Return / Copy ───────────────────────────────────────────────────────
	public static byte[] returnArray(byte[] a) {
		return a;
	}

	public static byte[][] returnArray(byte[][] a) {
		return a;
	}

	public static byte[] returnArrayPopulated(byte[] a) {
		byte[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static byte[][] returnArrayPopulated(byte[][] a) {
		byte[][] c = new byte[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static short[] returnArray(short[] a) {
		return a;
	}

	public static short[][] returnArray(short[][] a) {
		return a;
	}

	public static short[] returnArrayPopulated(short[] a) {
		short[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static short[][] returnArrayPopulated(short[][] a) {
		short[][] c = new short[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static int[] returnArray(int[] a) {
		return a;
	}

	public static int[][] returnArray(int[][] a) {
		return a;
	}

	public static int[] returnArrayPopulated(int[] a) {
		int[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static int[][] returnArrayPopulated(int[][] a) {
		int[][] c = new int[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static long[] returnArray(long[] a) {
		return a;
	}

	public static long[][] returnArray(long[][] a) {
		return a;
	}

	public static long[] returnArrayPopulated(long[] a) {
		long[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static long[][] returnArrayPopulated(long[][] a) {
		long[][] c = new long[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static float[] returnArray(float[] a) {
		return a;
	}

	public static float[][] returnArray(float[][] a) {
		return a;
	}

	public static float[] returnArrayPopulated(float[] a) {
		float[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static float[][] returnArrayPopulated(float[][] a) {
		float[][] c = new float[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static double[] returnArray(double[] a) {
		return a;
	}

	public static double[][] returnArray(double[][] a) {
		return a;
	}

	public static double[] returnArrayPopulated(double[] a) {
		double[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static double[][] returnArrayPopulated(double[][] a) {
		double[][] c = new double[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static char[] returnArray(char[] a) {
		return a;
	}

	public static char[][] returnArray(char[][] a) {
		return a;
	}

	public static char[] returnArrayPopulated(char[] a) {
		char[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static char[][] returnArrayPopulated(char[][] a) {
		char[][] c = new char[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	public static boolean[] returnArray(boolean[] a) {
		return a;
	}

	public static boolean[][] returnArray(boolean[][] a) {
		return a;
	}

	public static boolean[] returnArrayPopulated(boolean[] a) {
		boolean[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	public static boolean[][] returnArrayPopulated(boolean[][] a) {
		boolean[][] c = new boolean[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	// ─── New Array (fixed size) ──────────────────────────────────────────────
	public static byte[] newArrayByte(int s) {
		return new byte[s];
	}

	public static byte[][] newArrayByte(int s1, int s2) {
		return new byte[s1][s2];
	}

	public static byte[] newArrayPopulatedByte(int s) {
		return returnArrayPopulated(new byte[s]);
	}

	public static byte[][] newArrayPopulatedByte(int s1, int s2) {
		return returnArrayPopulated(new byte[s1][s2]);
	}

	public static short[] newArrayShort(int s) {
		return new short[s];
	}

	public static short[][] newArrayShort(int s1, int s2) {
		return new short[s1][s2];
	}

	public static short[] newArrayPopulatedShort(int s) {
		return returnArrayPopulated(new short[s]);
	}

	public static short[][] newArrayPopulatedShort(int s1, int s2) {
		return returnArrayPopulated(new short[s1][s2]);
	}

	public static int[] newArrayInt(int s) {
		return new int[s];
	}

	public static int[][] newArrayInt(int s1, int s2) {
		return new int[s1][s2];
	}

	public static int[] newArrayPopulatedInt(int s) {
		return returnArrayPopulated(new int[s]);
	}

	public static int[][] newArrayPopulatedInt(int s1, int s2) {
		return returnArrayPopulated(new int[s1][s2]);
	}

	public static long[] newArrayLong(int s) {
		return new long[s];
	}

	public static long[][] newArrayLong(int s1, int s2) {
		return new long[s1][s2];
	}

	public static long[] newArrayPopulatedLong(int s) {
		return returnArrayPopulated(new long[s]);
	}

	public static long[][] newArrayPopulatedLong(int s1, int s2) {
		return returnArrayPopulated(new long[s1][s2]);
	}

	public static float[] newArrayFloat(int s) {
		return new float[s];
	}

	public static float[][] newArrayFloat(int s1, int s2) {
		return new float[s1][s2];
	}

	public static float[] newArrayPopulatedFloat(int s) {
		return returnArrayPopulated(new float[s]);
	}

	public static float[][] newArrayPopulatedFloat(int s1, int s2) {
		return returnArrayPopulated(new float[s1][s2]);
	}

	public static double[] newArrayDouble(int s) {
		return new double[s];
	}

	public static double[][] newArrayDouble(int s1, int s2) {
		return new double[s1][s2];
	}

	public static double[] newArrayPopulatedDouble(int s) {
		return returnArrayPopulated(new double[s]);
	}

	public static double[][] newArrayPopulatedDouble(int s1, int s2) {
		return returnArrayPopulated(new double[s1][s2]);
	}

	public static char[] newArrayChar(int s) {
		return new char[s];
	}

	public static char[][] newArrayChar(int s1, int s2) {
		return new char[s1][s2];
	}

	public static char[] newArrayPopulatedChar(int s) {
		return returnArrayPopulated(new char[s]);
	}

	public static char[][] newArrayPopulatedChar(int s1, int s2) {
		return returnArrayPopulated(new char[s1][s2]);
	}

	public static boolean[] newArrayBoolean(int s) {
		return new boolean[s];
	}

	public static boolean[][] newArrayBoolean(int s1, int s2) {
		return new boolean[s1][s2];
	}

	public static boolean[] newArrayPopulatedBoolean(int s) {
		return returnArrayPopulated(new boolean[s]);
	}

	public static boolean[][] newArrayPopulatedBoolean(int s1, int s2) {
		return returnArrayPopulated(new boolean[s1][s2]);
	}

	public static String[] newArrayString(int s) {
		return new String[s];
	}

	public static String[][] newArrayString(int s1, int s2) {
		return new String[s1][s2];
	}

	public static Object[] newArrayObject(int s) {
		return new Object[s];
	}

	public static Object[][] newArrayObject(int s1, int s2) {
		return new Object[s1][s2];
	}

	// ─── To String ───────────────────────────────────────────────────────────
	public static String toString(byte[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (byte v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	public static String toString(byte[][] a) {
		StringBuilder sb = new StringBuilder();
		for (byte[] r : a) {
			for (byte v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(short[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (short v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	public static String toString(short[][] a) {
		StringBuilder sb = new StringBuilder();
		for (short[] r : a) {
			for (short v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(int[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (int v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	public static String toString(int[][] a) {
		StringBuilder sb = new StringBuilder();
		for (int[] r : a) {
			for (int v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(long[] a) {
		StringBuilder sb = new StringBuilder(a.length * 20);
		for (long v : a)
			sb.append(String.format("%-19d ", v));
		return sb.toString();
	}

	public static String toString(long[][] a) {
		StringBuilder sb = new StringBuilder();
		for (long[] r : a) {
			for (long v : r)
				sb.append(String.format("%-19d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(float[] a) {
		StringBuilder sb = new StringBuilder(a.length * 16);
		for (float v : a)
			sb.append(String.format("%-15f ", v));
		return sb.toString();
	}

	public static String toString(float[][] a) {
		StringBuilder sb = new StringBuilder();
		for (float[] r : a) {
			for (float v : r)
				sb.append(String.format("%-15f ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(double[] a) {
		StringBuilder sb = new StringBuilder(a.length * 21);
		for (double v : a)
			sb.append(String.format("%-20f ", v));
		return sb.toString();
	}

	public static String toString(double[][] a) {
		StringBuilder sb = new StringBuilder();
		for (double[] r : a) {
			for (double v : r)
				sb.append(String.format("%-20f ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(char[] a) {
		StringBuilder sb = new StringBuilder(a.length * 2);
		for (char v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	public static String toString(char[][] a) {
		StringBuilder sb = new StringBuilder();
		for (char[] r : a) {
			for (char v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(boolean[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (boolean v : a)
			sb.append(String.format("%-5s ", v));
		return sb.toString();
	}

	public static String toString(boolean[][] a) {
		StringBuilder sb = new StringBuilder();
		for (boolean[] r : a) {
			for (boolean v : r)
				sb.append(String.format("%-5s ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(String[] a) {
		StringBuilder sb = new StringBuilder();
		for (String v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	public static String toString(String[][] a) {
		StringBuilder sb = new StringBuilder();
		for (String[] r : a) {
			for (String v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}

	public static String toString(Object[] a) {
		StringBuilder sb = new StringBuilder();
		for (Object v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	public static String toString(Object[][] a) {
		StringBuilder sb = new StringBuilder();
		for (Object[] r : a) {
			for (Object v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}

	// ─── Swap ────────────────────────────────────────────────────────────────
	public static void swap(byte[] a, int f, int s) {
		byte t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(short[] a, int f, int s) {
		short t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(int[] a, int f, int s) {
		int t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(long[] a, int f, int s) {
		long t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(float[] a, int f, int s) {
		float t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(double[] a, int f, int s) {
		double t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(char[] a, int f, int s) {
		char t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(boolean[] a, int f, int s) {
		boolean t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(String[] a, int f, int s) {
		String t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	public static void swap(Object[] a, int f, int s) {
		Object t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	// ─── Reverse ─────────────────────────────────────────────────────────────
	public static void reverse(byte[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(byte[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(byte[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(short[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(short[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(short[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(int[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(int[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(int[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(long[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(long[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(long[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(float[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(float[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(float[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(double[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(double[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(double[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(char[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(char[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(char[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(boolean[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(boolean[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(boolean[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(String[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(String[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(String[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	public static void reverse(Object[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	public static void reverseV2(Object[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	public static void reverseRecursive(Object[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	// ─── Find ────────────────────────────────────────────────────────────────
	public static int findFirst(byte[] a, byte v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(byte[] a, byte v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(byte[][] a, byte v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(byte[][] a, byte v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(short[] a, short v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(short[] a, short v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(short[][] a, short v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(short[][] a, short v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(int[] a, int v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(int[] a, int v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(int[][] a, int v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(int[][] a, int v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(long[] a, long v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(long[] a, long v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(long[][] a, long v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(long[][] a, long v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(float[] a, float v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(float[] a, float v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(float[][] a, float v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(float[][] a, float v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(double[] a, double v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(double[] a, double v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(double[][] a, double v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(double[][] a, double v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(char[] a, char v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(char[] a, char v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(char[][] a, char v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(char[][] a, char v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(boolean[] a, boolean v) {
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				return i;
		return -1;
	}

	public static int[] findAll(boolean[] a, boolean v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i] == v)
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(boolean[][] a, boolean v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(boolean[][] a, boolean v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j] == v)
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(String[] a, String v) {
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				return i;
		return -1;
	}

	public static int[] findAll(String[] a, String v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(String[][] a, String v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(String[][] a, String v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j].equals(v))
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j].equals(v))
					r[x++] = new int[] { i, j };
		return r;
	}

	public static int findFirst(Object[] a, Object v) {
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				return i;
		return -1;
	}

	public static int[] findAll(Object[] a, Object v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				c++;
		int[] r = new int[c];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			if (a[i].equals(v))
				r[x++] = i;
		return r;
	}

	public static int[] findFirst(Object[][] a, Object v) {
		for (int i = 0; i < a.length; i++) {
			int r = findFirst(a[i], v);
			if (r != -1)
				return new int[] { i, r };
		}
		return new int[] { -1, -1 };
	}

	public static int[][] findAll(Object[][] a, Object v) {
		int c = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j].equals(v))
					c++;
		int[][] r = new int[c][];
		int x = 0;
		for (int i = 0; i < a.length; i++)
			for (int j = 0; j < a[i].length; j++)
				if (a[i][j].equals(v))
					r[x++] = new int[] { i, j };
		return r;
	}

	// ─── Is On Board ─────────────────────────────────────────────────────────
	public static boolean isOnBoard(byte[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(byte[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(short[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(short[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(int[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(int[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(long[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(long[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(float[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(float[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(double[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(double[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(char[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(char[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(boolean[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(boolean[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(String[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(String[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	public static boolean isOnBoard(Object[] a, int x) {
		return x >= 0 && x < a.length;
	}

	public static boolean isOnBoard(Object[][] a, int x, int y) {
		return x >= 0 && y >= 0 && x < a[0].length && y < a.length;
	}

	// ─── Flood Fill ──────────────────────────────────────────────────────────
	public static void floodFill(char[][] a, int x, int y) {
		if (x < 0 || y < 0 || y >= a.length || x >= a[y].length)
			return;
		if (a[y][x] == ' ') {
			a[y][x] = '*';
			floodFill(a, x, y - 1);
			floodFill(a, x + 1, y);
			floodFill(a, x, y + 1);
			floodFill(a, x - 1, y);
		}
	}

	// ─── Shuffle ─────────────────────────────────────────────────────────────
	public static void shuffle(byte[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(byte[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(short[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(short[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(int[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(int[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(long[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(long[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(float[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(float[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(double[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(double[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(char[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(char[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(boolean[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(boolean[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(String[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(String[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(Object[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(Object[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(byte[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(short[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(int[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(long[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(float[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(double[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(String[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(Object[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(char[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	public static void shuffle(boolean[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	// ─── Concat ──────────────────────────────────────────────────────────────
	public static byte[] concatArray(byte[] a1, byte[] a2) {
		byte[] r = new byte[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static short[] concatArray(short[] a1, short[] a2) {
		short[] r = new short[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static int[] concatArray(int[] a1, int[] a2) {
		int[] r = new int[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static long[] concatArray(long[] a1, long[] a2) {
		long[] r = new long[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static float[] concatArray(float[] a1, float[] a2) {
		float[] r = new float[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static double[] concatArray(double[] a1, double[] a2) {
		double[] r = new double[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static char[] concatArray(char[] a1, char[] a2) {
		char[] r = new char[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static boolean[] concatArray(boolean[] a1, boolean[] a2) {
		boolean[] r = new boolean[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static String[] concatArray(String[] a1, String[] a2) {
		String[] r = new String[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	public static Object[] concatArray(Object[] a1, Object[] a2) {
		Object[] r = new Object[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	// ─── Rotate ──────────────────────────────────────────────────────────────
	public static void rotate(byte[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			byte t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			byte t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(byte[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(short[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			short t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			short t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(short[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(int[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			int t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			int t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(int[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(long[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			long t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			long t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(long[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(float[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			float t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			float t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(float[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(double[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			double t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			double t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(double[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(char[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			char t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			char t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(char[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(boolean[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			boolean t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			boolean t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(boolean[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(String[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			String t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			String t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(String[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	public static void rotate(Object[] a, Direction d) {
		if (a.length < 2)
			return;
		if (d == Direction.RIGHT) {
			Object t = a[a.length - 1];
			for (int i = a.length - 1; i > 0; i--)
				a[i] = a[i - 1];
			a[0] = t;
		} else {
			Object t = a[0];
			for (int i = 0; i < a.length - 1; i++)
				a[i] = a[i + 1];
			a[a.length - 1] = t;
		}
	}

	public static void rotate(Object[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	// ─── Upside Down (reverse row order) ─────────────────────────────────────────
	public static void upsideDown(byte[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			byte[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(short[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			short[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(int[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			int[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(long[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			long[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(float[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			float[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(double[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			double[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(char[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			char[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(boolean[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			boolean[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(String[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			String[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	public static void upsideDown(Object[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			Object[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}
}