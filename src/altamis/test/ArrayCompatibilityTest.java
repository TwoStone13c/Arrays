package altamis.test;

import altamis.main.ArrayCreation;
import altamis.main.ArrayPrinting;
import altamis.main.ArraySearch;
import altamis.main.ArrayTransform;
import altamis.main.Direction;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Objects;

@SuppressWarnings("deprecation")
public final class ArrayCompatibilityTest {
	private ArrayCompatibilityTest() {
	}

	public static void main(String[] args) throws Exception {
		int tested = 0;
		for (Class<?> utilityClass : new Class<?>[] { ArrayCreation.class, ArrayPrinting.class,
				ArraySearch.class, ArrayTransform.class })
			tested += testMethods(utilityClass);
		int facadeTested = testMethods(altamis.main.ArraysHelper.class);

		int originalMethodCount = countPublicStaticMethods(altamis.deprecated.ArraysHelper.class);
		if (tested != originalMethodCount || facadeTested != originalMethodCount)
			throw new AssertionError("Tested " + tested + " utility methods, but the deprecated API has "
					+ originalMethodCount + " and the facade has " + facadeTested);
		System.out.println("Passed compatibility checks for all " + tested
				+ " utility methods and " + facadeTested + " facade methods.");
	}

	private static int testMethods(Class<?> utilityClass) throws Exception {
		int tested = 0;
		for (Method utilityMethod : utilityClass.getDeclaredMethods()) {
			if (!Modifier.isPublic(utilityMethod.getModifiers())
					|| !Modifier.isStatic(utilityMethod.getModifiers()))
				continue;

			Method originalMethod = findDeprecatedMethod(utilityMethod);
			Object[] utilityArgs;
			Object[] originalArgs;
			try {
				utilityArgs = createArguments(utilityMethod);
				originalArgs = createArguments(originalMethod);
			} catch (RuntimeException e) {
				throw new AssertionError("Could not build arguments for " + utilityMethod, e);
			}
			InvocationResult utilityCall = invoke(utilityMethod, utilityArgs);
			InvocationResult originalCall = invoke(originalMethod, originalArgs);

			assertReturnType(utilityMethod, utilityCall.result);
			assertReturnType(originalMethod, originalCall.result);
			assertEquivalent(utilityMethod, utilityCall.output, originalCall.output);
			if (!isRandomOperation(utilityMethod.getName())) {
				assertEquivalent(utilityMethod, utilityCall.result, originalCall.result);
				assertEquivalent(utilityMethod, utilityArgs, originalArgs);
			}
			tested++;
		}
		return tested;
	}

	private static int countPublicStaticMethods(Class<?> type) {
		int count = 0;
		for (Method method : type.getDeclaredMethods()) {
			if (Modifier.isPublic(method.getModifiers()) && Modifier.isStatic(method.getModifiers()))
				count++;
		}
		return count;
	}

	private static Method findDeprecatedMethod(Method utilityMethod) throws NoSuchMethodException {
		Class<?>[] parameterTypes = utilityMethod.getParameterTypes().clone();
		for (int i = 0; i < parameterTypes.length; i++) {
			if (parameterTypes[i] == Direction.class)
				parameterTypes[i] = altamis.deprecated.Direction.class;
		}
		return altamis.deprecated.ArraysHelper.class.getMethod(utilityMethod.getName(), parameterTypes);
	}

	private static Object[] createArguments(Method method) {
		Class<?>[] parameterTypes = method.getParameterTypes();
		Object[] args = new Object[parameterTypes.length];
		for (int i = 0; i < parameterTypes.length; i++) {
			Class<?> type = parameterTypes[i];
			if (type.isArray()) {
				args[i] = createArray(type);
			} else if (type == Direction.class) {
				args[i] = Direction.RIGHT;
			} else if (type == altamis.deprecated.Direction.class) {
				args[i] = altamis.deprecated.Direction.RIGHT;
			} else {
				args[i] = createScalar(method, i, type);
			}
		}
		return args;
	}

	private static Object createArray(Class<?> arrayType) {
		int dimensions = 0;
		Class<?> componentType = arrayType;
		while (componentType.isArray()) {
			dimensions++;
			componentType = componentType.getComponentType();
		}
		int[] lengths = new int[dimensions];
		for (int i = 0; i < dimensions; i++)
			lengths[i] = 4;
		Object array = Array.newInstance(componentType, lengths);
		fillArray(array, arrayType.getComponentType());
		return array;
	}

	private static void fillArray(Object array, Class<?> componentType) {
		int length = Array.getLength(array);
		if (componentType.isArray()) {
			for (int i = 0; i < length; i++)
				fillArray(Array.get(array, i), componentType.getComponentType());
			return;
		}
		Object value = scalarValue(componentType);
		for (int i = 0; i < length; i++)
			Array.set(array, i, value);
	}

	private static Object createScalar(Method method, int index, Class<?> type) {
		if (type == int.class) {
			if (method.getName().equals("reverse") || method.getName().equals("reverseRecursive")) {
				return index == 1 ? 0 : 3;
			}
			if (method.getName().equals("swap"))
				return index == 1 ? 0 : 1;
			if (method.getName().equals("populate"))
				return index % 2 == 1 ? 1 : 3;
			if (method.getName().startsWith("newRandomSize"))
				return index % 2 == 0 ? 1 : 3;
			if (method.getName().startsWith("newArray"))
				return 3;
			if (method.getName().equals("shuffle"))
				return 2;
			return 1;
		}
		if (isRangeArgument(method, index))
			return rangeValue(type, index);
		return scalarValue(type);
	}

	private static boolean isRangeArgument(Method method, int index) {
		return method.getName().equals("populate") && index > 0;
	}

	private static Object rangeValue(Class<?> type, int index) {
		int value = index % 2 == 1 ? 1 : 3;
		if (type == byte.class)
			return (byte) value;
		if (type == short.class)
			return (short) value;
		if (type == long.class)
			return (long) value;
		if (type == float.class)
			return (float) value;
		if (type == double.class)
			return (double) value;
		if (type == char.class)
			return index % 2 == 1 ? 'x' : 'z';
		return scalarValue(type);
	}

	private static Object scalarValue(Class<?> type) {
		if (type == byte.class)
			return (byte) 1;
		if (type == short.class)
			return (short) 1;
		if (type == int.class)
			return 1;
		if (type == long.class)
			return 1L;
		if (type == float.class)
			return 1.0f;
		if (type == double.class)
			return 1.0d;
		if (type == char.class)
			return 'x';
		if (type == boolean.class)
			return true;
		if (type == String.class)
			return "match";
		if (type == Object.class)
			return "match";
		throw new IllegalArgumentException("Unsupported parameter type: " + type);
	}

	private static InvocationResult invoke(Method method, Object[] args) throws Exception {
		ByteArrayOutputStream bytes = new ByteArrayOutputStream();
		PrintStream previousOut = System.out;
		try (PrintStream capturedOut = new PrintStream(bytes)) {
			System.setOut(capturedOut);
			Object result;
			try {
				result = method.invoke(null, args);
			} catch (InvocationTargetException e) {
				throw new AssertionError("Invocation failed: " + method, e.getCause());
			}
			capturedOut.flush();
			return new InvocationResult(result, bytes.toString());
		} finally {
			System.setOut(previousOut);
		}
	}

	private static final class InvocationResult {
		private final Object result;
		private final String output;

		private InvocationResult(Object result, String output) {
			this.result = result;
			this.output = output;
		}
	}

	private static boolean isRandomOperation(String methodName) {
		return methodName.equals("populate") || methodName.equals("shuffle")
				|| methodName.contains("Random") || methodName.contains("Populated");
	}

	private static void assertReturnType(Method method, Object result) {
		Class<?> returnType = method.getReturnType();
		if (returnType == void.class)
			return;
		if (returnType == boolean.class)
			returnType = Boolean.class;
		else if (returnType == byte.class)
			returnType = Byte.class;
		else if (returnType == short.class)
			returnType = Short.class;
		else if (returnType == int.class)
			returnType = Integer.class;
		else if (returnType == long.class)
			returnType = Long.class;
		else if (returnType == float.class)
			returnType = Float.class;
		else if (returnType == double.class)
			returnType = Double.class;
		else if (returnType == char.class)
			returnType = Character.class;
		if (result == null || !returnType.isInstance(result))
			throw new AssertionError("Unexpected return value from " + method);
	}

	private static void assertEquivalent(Method method, Object actual, Object expected) {
		if (!deepEquals(actual, expected))
			throw new AssertionError("Behavior differs from original for " + method);
	}

	private static boolean deepEquals(Object left, Object right) {
		if (left == right)
			return true;
		if (left == null || right == null)
			return false;
		if (left instanceof Enum<?> && right instanceof Enum<?>)
			return ((Enum<?>) left).name().equals(((Enum<?>) right).name());
		if (left.getClass() != right.getClass())
			return false;
		if (!left.getClass().isArray())
			return Objects.equals(left, right);
		int length = Array.getLength(left);
		if (length != Array.getLength(right))
			return false;
		for (int i = 0; i < length; i++) {
			if (!deepEquals(Array.get(left, i), Array.get(right, i)))
				return false;
		}
		return true;
	}
}
