package altamis.main;

import java.util.Random;

public class Arrays {
	static Random random = new Random();
	public static void printArray(Object[] array) {
		if (array == null) {
			return;
		}
		for (Object value : array) {
			System.out.printf("%-5s ", value);
		}
		System.out.println();
	}
	
	public static void printArray(Object[][] array) {
		if (array == null) {
			return;
		}
		for (Object[] values : array) {
			for (Object value : values) {
				System.out.printf("%-5s ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(byte[] array) {
		if (array == null) {
			return;
		}
		for (byte value : array) {
			System.out.printf("%-5d ", value);
		}
		System.out.println();
	}
	
	public static void printArray(byte[][] array) {
		if (array == null) {
			return;
		}
		for (byte[] values : array) {
			for (byte value : values) {
				System.out.printf("%-5d ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(short[] array) {
		if (array == null) {
			return;
		}
		for (short value : array) {
			System.out.printf("%-10d ", value);
		}
		System.out.println();
	}
	
	public static void printArray(short[][] array) {
		if (array == null) {
			return;
		}
		for (short[] values : array) {
			for (short value : values) {
				System.out.printf("%-10d ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(int[] array) {
		if (array == null) {
			return;
		}
		for (int value : array) {
			System.out.printf("%-15d ", value);
		}
		System.out.println();
	}
	
	public static void printArray(int[][] array) {
		if (array == null) {
			return;
		}
		for (int[] values : array) {
			for (int value : values) {
				System.out.printf("%-15d ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(long[] array) {
		if (array == null) {
			return;
		}
		for (long value : array) {
			System.out.printf("%-10d ", value);
		}
		System.out.println();
	}
	
	public static void printArray(long[][] array) {
		if (array == null) {
			return;
		}
		for (long[] values : array) {
			for (long value : values) {
				System.out.printf("%-10d ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(float[] array) {
		if (array == null) {
			return;
		}
		for (float value : array) {
			System.out.printf("%-15f ", value);
		}
		System.out.println();
	}
	
	public static void printArray(float[][] array) {
		if (array == null) {
			return;
		}
		for (float[] values : array) {
			for (float value : values) {
				System.out.printf("%-15f ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(double[] array) {
		if (array == null) {
			return;
		}
		for (double value : array) {
			System.out.printf("%-20f ", value);
		}
		System.out.println();
	}
	
	public static void printArray(double[][] array) {
		if (array == null) {
			return;
		}
		for (double[] values : array) {
			for (double value : values) {
				System.out.printf("%-20f ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(char[] array) {
		if (array == null) {
			return;
		}
		for (char value : array) {
			System.out.printf("%-5c ", value);
		}
		System.out.println();
	}
	
	public static void printArray(char[][] array) {
		if (array == null) {
			return;
		}
		for (char[] values : array) {
			for (char value : values) {
				System.out.printf("%-5c ", value);
			}
			System.out.println();
		}
	}
	
	public static void printArray(boolean[] array) {
		if (array == null) {
			return;
		}
		for (boolean value : array) {
			System.out.printf("%-5b ", value);
		}
		System.out.println();
	}
	
	public static void printArray(boolean[][] array) {
		if (array == null) {
			return;
		}
		for (boolean[] values : array) {
			for (boolean value : values) {
				System.out.printf("%-5b ", value);
			}
			System.out.println();
		}
	}
	
	public static void populate(byte[] array) {
		random.nextBytes(array);
	}
	
	public static void populate(byte[][] array) {
		for (int i = 0; i < array.length; i++) {
			random.nextBytes(array[i]);
		}
	}
	
	public static void populate(byte[] array, byte base, byte maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] = (byte) (random.nextInt(range) + base);
		}
	}
	
	public static void populate(byte[][] array, byte base, byte maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = (byte) (random.nextInt(range) + base);
			}
		}
	}
	
	public static void populate(short[] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = (short) random.nextInt();
		}
	}
	
	public static void populate(short[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = (short) random.nextInt();
			}
		}
	}
	
	public static void populate(short[] array, short base, short maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] = (short) (random.nextInt(range) + base);
		}
	}
	
	public static void populate(short[][] array, short base, short maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = (short) (random.nextInt(range) + base);
			}
		}
	}
	
	public static void populate(int[] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextInt();
		}
	}
	
	public static void populate(int[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextInt();
			}
		}
	}
	
	public static void populate(int[] array, int base, int maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextInt(range) + base;
		}
	}
	
	public static void populate(int[][] array, int base, int maxExclusive) {
		int range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextInt(range) + base;
			}
		}
	}
	
	public static void populate(long[] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextLong();
		}
	}
	
	public static void populate(long[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextLong();
			}
		}
	}
	
	public static void populate(long[] array, long base, long maxExclusive) {
		long range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] =  random.nextLong(range) + base;
		}
	}
	
	public static void populate(long[][] array, long base, long maxExclusive) {
		long range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextLong(range) + base;
			}
		}
	}
	
	public static void populate(float[] array) {
	    float range = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
	    for (int i = 0; i < array.length; i++) {
	        array[i] = random.nextFloat(range) + Integer.MIN_VALUE;
	    }
	}
	
	public static void populate(float[][] array) {
	    float range = (float) Integer.MAX_VALUE - Integer.MIN_VALUE;
	    for (int i = 0; i < array.length; i++) {
	        for (int a = 0; a < array[i].length; a++) {
	            array[i][a] = random.nextFloat(range) + Integer.MIN_VALUE;
	        }
	    }
	}
	
	public static void populate(float[] array, float base, float maxExclusive) {
		float range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextFloat(range) + base;
		}
	}
	
	public static void populate(float[][] array, float base, float maxExclusive) {
		float range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextFloat(range) + base;
			}
		}
	}
	
	public static void populate(double[] array) {
	    double range = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
	    for (int i = 0; i < array.length; i++) {
	        array[i] = random.nextDouble(range) + Integer.MIN_VALUE;
	    }
	}
	
	public static void populate(double[][] array) {
	    double range = (double) Integer.MAX_VALUE - Integer.MIN_VALUE;
	    for (int i = 0; i < array.length; i++) {
	        for (int a = 0; a < array[i].length; a++) {
	            array[i][a] = random.nextDouble(range) + Integer.MIN_VALUE;
	        }
	    }
	}
	
	public static void populate(double[] array, double base, double maxExclusive) {
		double range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextDouble(range) + base;
		}
	}
	
	public static void populate(double[][] array, double base, double maxExclusive) {
		double range = maxExclusive - base;
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextDouble(range) + base;
			}
		}
	}
	
	public static void populate(boolean[] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = random.nextBoolean();
		}
	}
	
	public static void populate(boolean[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = random.nextBoolean();
			}
		}
	}
	
	public static void populate(char[] array) {
		for (int i = 0; i < array.length; i++) {
			array[i] = (char)(random.nextInt(95) + 32);
		}
	}
	
	public static void populate(char[][] array) {
		for (int i = 0; i < array.length; i++) {
			for (int a = 0; a < array[i].length; a++) {
				array[i][a] = (char)(random.nextInt(95) + 32);
			}
		}
	}
}
