package altamis.beta;

import java.util.Arrays;
import java.util.Random;

/** Creates, populates, and copies arrays. */
public final class ArrayCreation {
	private static final Random random = new Random();

	private ArrayCreation() {
	}

	// ─── Populate ────────────────────────────────────────────────────────────
	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(byte[] a) {
		random.nextBytes(a);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(byte[][] a) {
		for (byte[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(byte[] a, byte b, byte m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (byte) (random.nextInt(r) + b);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(byte[][] a, byte b, byte m) {
		for (byte[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(short[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = (short) random.nextInt();
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(short[][] a) {
		for (short[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(short[] a, short b, short m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (short) (random.nextInt(r) + b);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(short[][] a, short b, short m) {
		for (short[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(int[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextInt();
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(int[][] a) {
		for (int[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(int[] a, int b, int m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextInt(r) + b;
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(int[][] a, int b, int m) {
		for (int[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(long[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextLong();
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(long[][] a) {
		for (long[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(long[] a, long b, long m) {
		long r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextLong(r) + b;
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(long[][] a, long b, long m) {
		for (long[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(float[] a) {
		float r = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextFloat(r) + Integer.MIN_VALUE;
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(float[][] a) {
		for (float[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(float[] a, float b, float m) {
		float r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextFloat(r) + b;
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(float[][] a, float b, float m) {
		for (float[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(double[] a) {
		double r = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextDouble(r) + Integer.MIN_VALUE;
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(double[][] a) {
		for (double[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(double[] a, double b, double m) {
		double r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextDouble(r) + b;
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(double[][] a, double b, double m) {
		for (double[] r : a)
			populate(r, b, m);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(boolean[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = random.nextBoolean();
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(boolean[][] a) {
		for (boolean[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(char[] a) {
		for (int i = 0; i < a.length; i++)
			a[i] = (char) (random.nextInt(95) + 32);
	}

	/**
	 * Fills the supplied array with randomly generated values.
	 * @param a array to fill with random values
	 */
	public static void populate(char[][] a) {
		for (char[] r : a)
			populate(r);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(char[] a, char b, char m) {
		int r = m - b;
		for (int i = 0; i < a.length; i++)
			a[i] = (char) (random.nextInt(r) + b);
	}

	/**
	 * Fills the supplied array with randomly generated values within the specified range.
	 * @param a array to fill with random values
	 * @param b inclusive lower bound for generated values
	 * @param m exclusive upper bound for generated values; must be greater than {@code b}
	 */
	public static void populate(char[][] a, char b, char m) {
		for (char[] r : a)
			populate(r, b, m);
	}

	// ─── Random Size (empty) ─────────────────────────────────────────────────
	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static byte[] newRandomSize1dArrayByte() {
		return new byte[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static byte[] newRandomSize1dArrayByte(int b, int m) {
		return new byte[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayByte() {
		int s = random.nextInt(1000);
		return new byte[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayByte(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new byte[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayByte(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new byte[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static short[] newRandomSize1dArrayShort() {
		return new short[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static short[] newRandomSize1dArrayShort(int b, int m) {
		return new short[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShort() {
		int s = random.nextInt(1000);
		return new short[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShort(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new short[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShort(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new short[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static int[] newRandomSize1dArrayInt() {
		return new int[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static int[] newRandomSize1dArrayInt(int b, int m) {
		return new int[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayInt() {
		int s = random.nextInt(1000);
		return new int[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayInt(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new int[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayInt(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new int[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static long[] newRandomSize1dArrayLong() {
		return new long[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static long[] newRandomSize1dArrayLong(int b, int m) {
		return new long[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLong() {
		int s = random.nextInt(1000);
		return new long[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLong(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new long[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLong(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new long[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static float[] newRandomSize1dArrayFloat() {
		return new float[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static float[] newRandomSize1dArrayFloat(int b, int m) {
		return new float[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloat() {
		int s = random.nextInt(1000);
		return new float[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloat(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new float[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloat(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new float[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static double[] newRandomSize1dArrayDouble() {
		return new double[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static double[] newRandomSize1dArrayDouble(int b, int m) {
		return new double[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDouble() {
		int s = random.nextInt(1000);
		return new double[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDouble(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new double[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDouble(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new double[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static char[] newRandomSize1dArrayChar() {
		return new char[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static char[] newRandomSize1dArrayChar(int b, int m) {
		return new char[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayChar() {
		int s = random.nextInt(1000);
		return new char[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayChar(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new char[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayChar(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new char[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static boolean[] newRandomSize1dArrayBoolean() {
		return new boolean[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static boolean[] newRandomSize1dArrayBoolean(int b, int m) {
		return new boolean[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBoolean() {
		int s = random.nextInt(1000);
		return new boolean[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBoolean(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new boolean[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBoolean(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new boolean[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static String[] newRandomSize1dArrayString() {
		return new String[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static String[] newRandomSize1dArrayString(int b, int m) {
		return new String[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static String[][] newRandomSize2dArrayString() {
		int s = random.nextInt(1000);
		return new String[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static String[][] newRandomSize2dArrayString(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new String[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static String[][] newRandomSize2dArrayString(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new String[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000).
	 * @return the newly created array
	 */
	public static Object[] newRandomSize1dArrayObject() {
		return new Object[random.nextInt(1000)];
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static Object[] newRandomSize1dArrayObject(int b, int m) {
		return new Object[random.nextInt(m - b) + b];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000).
	 * @return the newly created array
	 */
	public static Object[][] newRandomSize2dArrayObject() {
		int s = random.nextInt(1000);
		return new Object[s][s];
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m).
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static Object[][] newRandomSize2dArrayObject(int b, int m) {
		int s = random.nextInt(m - b) + b;
		return new Object[s][s];
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static Object[][] newRandomSize2dArrayObject(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		return new Object[s1][s2];
	}

	// ─── Random Size (populated) ─────────────────────────────────────────────
	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static byte[] newRandomSize1dArrayBytePopulated() {
		byte[] a = new byte[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static byte[] newRandomSize1dArrayBytePopulated(int b, int m) {
		byte[] a = new byte[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayBytePopulated() {
		int s = random.nextInt(1000);
		byte[][] a = new byte[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayBytePopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		byte[][] a = new byte[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static byte[][] newRandomSize2dArrayBytePopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		byte[][] a = new byte[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static short[] newRandomSize1dArrayShortPopulated() {
		short[] a = new short[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static short[] newRandomSize1dArrayShortPopulated(int b, int m) {
		short[] a = new short[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShortPopulated() {
		int s = random.nextInt(1000);
		short[][] a = new short[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShortPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		short[][] a = new short[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static short[][] newRandomSize2dArrayShortPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		short[][] a = new short[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static int[] newRandomSize1dArrayIntPopulated() {
		int[] a = new int[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static int[] newRandomSize1dArrayIntPopulated(int b, int m) {
		int[] a = new int[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayIntPopulated() {
		int s = random.nextInt(1000);
		int[][] a = new int[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayIntPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		int[][] a = new int[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static int[][] newRandomSize2dArrayIntPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		int[][] a = new int[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static long[] newRandomSize1dArrayLongPopulated() {
		long[] a = new long[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static long[] newRandomSize1dArrayLongPopulated(int b, int m) {
		long[] a = new long[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLongPopulated() {
		int s = random.nextInt(1000);
		long[][] a = new long[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLongPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		long[][] a = new long[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static long[][] newRandomSize2dArrayLongPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		long[][] a = new long[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static float[] newRandomSize1dArrayFloatPopulated() {
		float[] a = new float[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static float[] newRandomSize1dArrayFloatPopulated(int b, int m) {
		float[] a = new float[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloatPopulated() {
		int s = random.nextInt(1000);
		float[][] a = new float[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloatPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		float[][] a = new float[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static float[][] newRandomSize2dArrayFloatPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		float[][] a = new float[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static double[] newRandomSize1dArrayDoublePopulated() {
		double[] a = new double[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static double[] newRandomSize1dArrayDoublePopulated(int b, int m) {
		double[] a = new double[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDoublePopulated() {
		int s = random.nextInt(1000);
		double[][] a = new double[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDoublePopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		double[][] a = new double[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static double[][] newRandomSize2dArrayDoublePopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		double[][] a = new double[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static char[] newRandomSize1dArrayCharPopulated() {
		char[] a = new char[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static char[] newRandomSize1dArrayCharPopulated(int b, int m) {
		char[] a = new char[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayCharPopulated() {
		int s = random.nextInt(1000);
		char[][] a = new char[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayCharPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		char[][] a = new char[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static char[][] newRandomSize2dArrayCharPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		char[][] a = new char[s1][s2];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static boolean[] newRandomSize1dArrayBooleanPopulated() {
		boolean[] a = new boolean[random.nextInt(1000)];
		populate(a);
		return a;
	}

	/**
	 * Creates a one-dimensional array with a random length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static boolean[] newRandomSize1dArrayBooleanPopulated(int b, int m) {
		boolean[] a = new boolean[random.nextInt(m - b) + b];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [0, 1000) and fills it with random values.
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBooleanPopulated() {
		int s = random.nextInt(1000);
		boolean[][] a = new boolean[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a square two-dimensional array with a random side length in [b, m) and fills it with random values.
	 * @param b inclusive lower bound for the generated size
	 * @param m exclusive upper bound for the generated size; must be greater than {@code b}
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int b, int m) {
		int s = random.nextInt(m - b) + b;
		boolean[][] a = new boolean[s][s];
		populate(a);
		return a;
	}

	/**
	 * Creates a two-dimensional array with independently random row and column counts and fills it with random values.
	 * @param b1 inclusive lower bound for the row count
	 * @param m1 exclusive upper bound for the row count; must be greater than {@code b1}
	 * @param b2 inclusive lower bound for the column count
	 * @param m2 exclusive upper bound for the column count; must be greater than {@code b2}
	 * @return the newly created array
	 */
	public static boolean[][] newRandomSize2dArrayBooleanPopulated(int b1, int m1, int b2, int m2) {
		int s1 = random.nextInt(m1 - b1) + b1, s2 = random.nextInt(m2 - b2) + b2;
		boolean[][] a = new boolean[s1][s2];
		populate(a);
		return a;
	}

	// ─── Return / Copy ───────────────────────────────────────────────────────
	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static byte[] returnArray(byte[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static byte[][] returnArray(byte[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static byte[] returnArrayPopulated(byte[] a) {
		byte[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static byte[][] returnArrayPopulated(byte[][] a) {
		byte[][] c = new byte[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static short[] returnArray(short[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static short[][] returnArray(short[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static short[] returnArrayPopulated(short[] a) {
		short[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static short[][] returnArrayPopulated(short[][] a) {
		short[][] c = new short[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static int[] returnArray(int[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static int[][] returnArray(int[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static int[] returnArrayPopulated(int[] a) {
		int[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static int[][] returnArrayPopulated(int[][] a) {
		int[][] c = new int[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static long[] returnArray(long[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static long[][] returnArray(long[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static long[] returnArrayPopulated(long[] a) {
		long[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static long[][] returnArrayPopulated(long[][] a) {
		long[][] c = new long[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static float[] returnArray(float[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static float[][] returnArray(float[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static float[] returnArrayPopulated(float[] a) {
		float[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static float[][] returnArrayPopulated(float[][] a) {
		float[][] c = new float[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static double[] returnArray(double[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static double[][] returnArray(double[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static double[] returnArrayPopulated(double[] a) {
		double[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static double[][] returnArrayPopulated(double[][] a) {
		double[][] c = new double[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static char[] returnArray(char[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static char[][] returnArray(char[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static char[] returnArrayPopulated(char[] a) {
		char[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static char[][] returnArrayPopulated(char[][] a) {
		char[][] c = new char[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static boolean[] returnArray(boolean[] a) {
		return a;
	}

	/**
	 * Returns the supplied array reference without copying it.
	 * @param a source array
	 * @return the same array reference passed as {@code a}
	 */
	public static boolean[][] returnArray(boolean[][] a) {
		return a;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static boolean[] returnArrayPopulated(boolean[] a) {
		boolean[] c = Arrays.copyOf(a, a.length);
		populate(c);
		return c;
	}

	/**
	 * Returns a copy of the supplied array filled with random values.
	 * @param a source array
	 * @return a populated copy of {@code a}
	 */
	public static boolean[][] returnArrayPopulated(boolean[][] a) {
		boolean[][] c = new boolean[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = Arrays.copyOf(a[i], a[i].length);
		populate(c);
		return c;
	}

	// ─── New Array (fixed size) ──────────────────────────────────────────────
	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static byte[] newArrayByte(int s) {
		return new byte[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static byte[][] newArrayByte(int s1, int s2) {
		return new byte[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static byte[] newArrayPopulatedByte(int s) {
		return returnArrayPopulated(new byte[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static byte[][] newArrayPopulatedByte(int s1, int s2) {
		return returnArrayPopulated(new byte[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static short[] newArrayShort(int s) {
		return new short[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static short[][] newArrayShort(int s1, int s2) {
		return new short[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static short[] newArrayPopulatedShort(int s) {
		return returnArrayPopulated(new short[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static short[][] newArrayPopulatedShort(int s1, int s2) {
		return returnArrayPopulated(new short[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static int[] newArrayInt(int s) {
		return new int[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static int[][] newArrayInt(int s1, int s2) {
		return new int[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static int[] newArrayPopulatedInt(int s) {
		return returnArrayPopulated(new int[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static int[][] newArrayPopulatedInt(int s1, int s2) {
		return returnArrayPopulated(new int[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static long[] newArrayLong(int s) {
		return new long[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static long[][] newArrayLong(int s1, int s2) {
		return new long[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static long[] newArrayPopulatedLong(int s) {
		return returnArrayPopulated(new long[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static long[][] newArrayPopulatedLong(int s1, int s2) {
		return returnArrayPopulated(new long[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static float[] newArrayFloat(int s) {
		return new float[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static float[][] newArrayFloat(int s1, int s2) {
		return new float[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static float[] newArrayPopulatedFloat(int s) {
		return returnArrayPopulated(new float[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static float[][] newArrayPopulatedFloat(int s1, int s2) {
		return returnArrayPopulated(new float[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static double[] newArrayDouble(int s) {
		return new double[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static double[][] newArrayDouble(int s1, int s2) {
		return new double[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static double[] newArrayPopulatedDouble(int s) {
		return returnArrayPopulated(new double[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static double[][] newArrayPopulatedDouble(int s1, int s2) {
		return returnArrayPopulated(new double[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static char[] newArrayChar(int s) {
		return new char[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static char[][] newArrayChar(int s1, int s2) {
		return new char[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static char[] newArrayPopulatedChar(int s) {
		return returnArrayPopulated(new char[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static char[][] newArrayPopulatedChar(int s1, int s2) {
		return returnArrayPopulated(new char[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static boolean[] newArrayBoolean(int s) {
		return new boolean[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static boolean[][] newArrayBoolean(int s1, int s2) {
		return new boolean[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions and fills it with random values.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static boolean[] newArrayPopulatedBoolean(int s) {
		return returnArrayPopulated(new boolean[s]);
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions and fills it with random values.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static boolean[][] newArrayPopulatedBoolean(int s1, int s2) {
		return returnArrayPopulated(new boolean[s1][s2]);
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static String[] newArrayString(int s) {
		return new String[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static String[][] newArrayString(int s1, int s2) {
		return new String[s1][s2];
	}

	/**
	 * Creates a one-dimensional array with the specified dimensions.
	 * @param s array length or row count
	 * @return the newly created array
	 */
	public static Object[] newArrayObject(int s) {
		return new Object[s];
	}

	/**
	 * Creates a two-dimensional array with the specified dimensions.
	 * @param s1 row count
	 * @param s2 column count
	 * @return the newly created array
	 */
	public static Object[][] newArrayObject(int s1, int s2) {
		return new Object[s1][s2];
	}
}
