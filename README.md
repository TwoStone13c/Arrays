# Arrays

Arrays is a Java library of convenience methods for creating, printing,
searching, and transforming one- and two-dimensional arrays.

## API

The current API is in `altamis.main`:

- `ArraysHelper` is a single-class facade for all utility methods.
- `ArrayCreation` creates, populates, and copies arrays.
- `ArrayPrinting` prints arrays and formats them as strings.
- `ArraySearch` searches arrays and provides bounds-checking and flood-fill
  helpers.
- `ArrayTransform` swaps, reverses, shuffles, concatenates, and rotates arrays.
- `Direction` specifies left or right rotation.

The original API remains in `altamis.deprecated` for compatibility. Use
`altamis.main` for new code.

## Example

Create an array, fill it with random integers from `0` (inclusive) to `10`
(exclusive), search it, rotate it, and format it:

```java
import altamis.main.ArraysHelper;
import altamis.main.Direction;

int[] values = ArraysHelper.newArrayInt(5);
ArraysHelper.populate(values, 0, 10);

int index = ArraysHelper.findFirst(values, 7);
ArraysHelper.rotate(values, 2, Direction.RIGHT);
System.out.println(ArraysHelper.toString(values));
```

For two-dimensional arrays, `ArraysHelper.upsideDown(matrix)` reverses the row
order, and `ArraysHelper.findAll(matrix, value)` returns the coordinates of
each match. You can also import the focused utility classes directly, such as
`ArrayCreation` or `ArraySearch`.

## Requirements

- JDK 17 or newer
- Gradle Wrapper (included; no separate Gradle installation required)

On macOS and Linux, run `./gradlew`. On Windows, use `gradlew.bat`.

## Gradle tasks

Run a full build, including compilation, Javadocs, JAR packaging, and the
compatibility check:

```sh
./gradlew build
```

Common individual tasks:

```sh
./gradlew test        # Run the API compatibility check
./gradlew jar         # Build the library JAR
./gradlew sourcesJar  # Build a JAR containing the Java sources
./gradlew javadoc     # Generate API documentation
./gradlew javadocJar  # Build a JAR containing the documentation
./gradlew clean       # Remove generated build files
```

Artifacts are written to `build/libs/`:

- `arrays-1.0.0.jar` — compiled library
- `arrays-1.0.0-sources.jar` — library sources
- `arrays-1.0.0-javadoc.jar` — generated API documentation

To prepare a release with a new version, update `version` in `build.gradle`,
then run `./gradlew clean build`. Upload the generated JAR from `build/libs/`
to the corresponding GitHub Release.

The compatibility check exercises all reorganized utility methods and the
`ArraysHelper` facade against the original `altamis.deprecated.ArraysHelper`
API. It compares deterministic results, mutations, and printed output;
randomized methods are invoked and their return types checked.
