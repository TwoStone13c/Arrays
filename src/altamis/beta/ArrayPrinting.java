package altamis.beta;

import java.util.function.IntFunction;

/** Prints arrays and formats them as strings. */
public final class ArrayPrinting {
	private ArrayPrinting() {
	}

	// ─── Printing ────────────────────────────────────────────────────────────
	private static void printRow(IntFunction<String> fmt, int length) {
		StringBuilder sb = new StringBuilder(length * 16);
		for (int i = 0; i < length; i++)
			sb.append(fmt.apply(i)).append(' ');
		System.out.println(sb);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(Object[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5s", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(Object[][] a) {
		if (a == null)
			return;
		for (Object[] r : a)
			printRow(i -> String.format("%-5s", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(byte[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5d", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(byte[][] a) {
		if (a == null)
			return;
		for (byte[] r : a)
			printRow(i -> String.format("%-5d", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(short[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-10d", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(short[][] a) {
		if (a == null)
			return;
		for (short[] r : a)
			printRow(i -> String.format("%-10d", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(int[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-15d", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(int[][] a) {
		if (a == null)
			return;
		for (int[] r : a)
			printRow(i -> String.format("%-15d", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(long[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-19d", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(long[][] a) {
		if (a == null)
			return;
		for (long[] r : a)
			printRow(i -> String.format("%-19d", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(float[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-15f", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(float[][] a) {
		if (a == null)
			return;
		for (float[] r : a)
			printRow(i -> String.format("%-15f", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(double[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-20f", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(double[][] a) {
		if (a == null)
			return;
		for (double[] r : a)
			printRow(i -> String.format("%-20f", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(char[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5c", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(char[][] a) {
		if (a == null)
			return;
		for (char[] r : a)
			printRow(i -> String.format("%-5c", r[i]), r.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(boolean[] a) {
		if (a == null)
			return;
		printRow(i -> String.format("%-5b", a[i]), a.length);
	}

	/**
	 * Prints the supplied array to standard output.
	 * @param a array to format
	 */
	public static void printArray(boolean[][] a) {
		if (a == null)
			return;
		for (boolean[] r : a)
			printRow(i -> String.format("%-5b", r[i]), r.length);
	}

	// ─── To String ───────────────────────────────────────────────────────────
	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(byte[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (byte v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(byte[][] a) {
		StringBuilder sb = new StringBuilder();
		for (byte[] r : a) {
			for (byte v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(short[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (short v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(short[][] a) {
		StringBuilder sb = new StringBuilder();
		for (short[] r : a) {
			for (short v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(int[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (int v : a)
			sb.append(String.format("%-5d ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(int[][] a) {
		StringBuilder sb = new StringBuilder();
		for (int[] r : a) {
			for (int v : r)
				sb.append(String.format("%-5d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(long[] a) {
		StringBuilder sb = new StringBuilder(a.length * 20);
		for (long v : a)
			sb.append(String.format("%-19d ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(long[][] a) {
		StringBuilder sb = new StringBuilder();
		for (long[] r : a) {
			for (long v : r)
				sb.append(String.format("%-19d ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(float[] a) {
		StringBuilder sb = new StringBuilder(a.length * 16);
		for (float v : a)
			sb.append(String.format("%-15f ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(float[][] a) {
		StringBuilder sb = new StringBuilder();
		for (float[] r : a) {
			for (float v : r)
				sb.append(String.format("%-15f ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(double[] a) {
		StringBuilder sb = new StringBuilder(a.length * 21);
		for (double v : a)
			sb.append(String.format("%-20f ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(double[][] a) {
		StringBuilder sb = new StringBuilder();
		for (double[] r : a) {
			for (double v : r)
				sb.append(String.format("%-20f ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(char[] a) {
		StringBuilder sb = new StringBuilder(a.length * 2);
		for (char v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(char[][] a) {
		StringBuilder sb = new StringBuilder();
		for (char[] r : a) {
			for (char v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(boolean[] a) {
		StringBuilder sb = new StringBuilder(a.length * 6);
		for (boolean v : a)
			sb.append(String.format("%-5s ", v));
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(boolean[][] a) {
		StringBuilder sb = new StringBuilder();
		for (boolean[] r : a) {
			for (boolean v : r)
				sb.append(String.format("%-5s ", v));
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(String[] a) {
		StringBuilder sb = new StringBuilder();
		for (String v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(String[][] a) {
		StringBuilder sb = new StringBuilder();
		for (String[] r : a) {
			for (String v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(Object[] a) {
		StringBuilder sb = new StringBuilder();
		for (Object v : a)
			sb.append(v).append(' ');
		return sb.toString();
	}

	/**
	 * Returns a formatted string representation of the supplied array.
	 * @param a array to format
	 * @return formatted representation of the array
	 */
	public static String toString(Object[][] a) {
		StringBuilder sb = new StringBuilder();
		for (Object[] r : a) {
			for (Object v : r)
				sb.append(v).append(' ');
			sb.append('\n');
		}
		return sb.toString();
	}
}
