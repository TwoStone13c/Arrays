package altamis.beta;

import java.util.Arrays;
import java.util.Random;

/** Creates, populates, and copies arrays. */
public final class ArrayCreation {
	private static final Random random = new Random();

	private ArrayCreation() {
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
}
