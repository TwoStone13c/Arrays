package altamis.main;

import java.util.Random;

/** Swaps, reverses, shuffles, concatenates, and rotates arrays. */
public final class ArrayTransform {
	private static final Random random = new Random();

	private ArrayTransform() {
	}

	// ─── Swap ────────────────────────────────────────────────────────────────
	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(byte[] a, int f, int s) {
		byte t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(short[] a, int f, int s) {
		short t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(int[] a, int f, int s) {
		int t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(long[] a, int f, int s) {
		long t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(float[] a, int f, int s) {
		float t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(double[] a, int f, int s) {
		double t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(char[] a, int f, int s) {
		char t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(boolean[] a, int f, int s) {
		boolean t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(String[] a, int f, int s) {
		String t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	/**
	 * Exchanges two elements of the array in place.
	 * @param a array to modify
	 * @param f index of the first element to exchange
	 * @param s index of the second element to exchange
	 */
	public static void swap(Object[] a, int f, int s) {
		Object t = a[f];
		a[f] = a[s];
		a[s] = t;
	}

	// ─── Reverse ─────────────────────────────────────────────────────────────
	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(byte[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(byte[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(byte[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(short[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(short[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(short[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(int[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(int[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(int[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(long[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(long[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(long[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(float[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(float[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(float[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(double[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(double[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(double[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(char[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(char[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(char[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(boolean[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(boolean[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(boolean[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(String[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(String[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(String[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverse(Object[] a, int s, int e) {
		while (s < e) {
			swap(a, s, e);
			s++;
			e--;
		}
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseV2(Object[] a, int s, int e) {
		for (int i = 0; i < (e - s) / 2; i++)
			swap(a, i + s, e - i);
	}

	/**
	 * Reverses the inclusive range of the array in place.
	 * @param a array to reverse in place
	 * @param s inclusive start index
	 * @param e inclusive end index
	 */
	public static void reverseRecursive(Object[] a, int s, int e) {
		if (s < e) {
			swap(a, s, e);
			reverseRecursive(a, s + 1, e - 1);
		}
	}

	// ─── Shuffle ─────────────────────────────────────────────────────────────
	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(byte[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(byte[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(short[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(short[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(int[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(int[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(long[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(long[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(float[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(float[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(double[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(double[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(char[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(char[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(boolean[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(boolean[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(String[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(String[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 */
	public static void shuffle(Object[] a) {
		int m = Math.max(10, a.length / 10);
		for (int i = 0; i < m; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(Object[] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(byte[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(short[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(int[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(long[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(float[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(double[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(String[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(Object[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(char[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	/**
	 * Randomly reorders the array in place by performing random swaps.
	 * @param a array to shuffle in place
	 * @param t number of random swaps to perform
	 */
	public static void shuffle(boolean[][] a, int t) {
		for (int i = 0; i < t; i++)
			swap(a, random.nextInt(a.length), random.nextInt(a.length));
	}

	// ─── Concat ──────────────────────────────────────────────────────────────
	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static byte[] concatArray(byte[] a1, byte[] a2) {
		byte[] r = new byte[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static short[] concatArray(short[] a1, short[] a2) {
		short[] r = new short[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static int[] concatArray(int[] a1, int[] a2) {
		int[] r = new int[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static long[] concatArray(long[] a1, long[] a2) {
		long[] r = new long[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static float[] concatArray(float[] a1, float[] a2) {
		float[] r = new float[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static double[] concatArray(double[] a1, double[] a2) {
		double[] r = new double[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static char[] concatArray(char[] a1, char[] a2) {
		char[] r = new char[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static boolean[] concatArray(boolean[] a1, boolean[] a2) {
		boolean[] r = new boolean[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static String[] concatArray(String[] a1, String[] a2) {
		String[] r = new String[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	/**
	 * Returns a new array containing the elements of both input arrays in order.
	 * @param a1 first array in the result
	 * @param a2 second array in the result
	 * @return a new array containing {@code a1} followed by {@code a2}
	 */
	public static Object[] concatArray(Object[] a1, Object[] a2) {
		Object[] r = new Object[a1.length + a2.length];
		System.arraycopy(a1, 0, r, 0, a1.length);
		System.arraycopy(a2, 0, r, a1.length, a2.length);
		return r;
	}

	// ─── Rotate ──────────────────────────────────────────────────────────────
	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(byte[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(short[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(int[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(long[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(float[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(double[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(char[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(boolean[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(String[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param d direction of rotation
	 */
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

	/**
	 * Rotates the array in place in the specified direction.
	 * @param a array to rotate in place
	 * @param n number of positions to rotate
	 * @param d direction of rotation
	 */
	public static void rotate(Object[] a, int n, Direction d) {
		if (a.length == 0)
			return;
		for (int i = 0; i < n % a.length; i++)
			rotate(a, d);
	}

	// ─── Upside Down (reverse row order) ─────────────────────────────────────────
	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(byte[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			byte[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(short[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			short[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(int[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			int[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(long[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			long[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(float[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			float[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(double[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			double[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(char[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			char[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(boolean[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			boolean[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(String[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			String[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}

	/**
	 * Reverses the order of the rows in the supplied array in place.
	 * @param a two-dimensional array whose row order is reversed
	 */
	public static void upsideDown(Object[][] a) {
		for (int i = 0; i < a.length / 2; i++) {
			Object[] t = a[i];
			int e = a.length - 1 - i;
			a[i] = a[e];
			a[e] = t;
		}
	}
}
