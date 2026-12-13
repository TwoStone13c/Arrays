package altamis.beta;


/** Searches arrays and performs basic board and flood-fill operations. */
public final class ArraySearch {
	private ArraySearch() {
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
}
