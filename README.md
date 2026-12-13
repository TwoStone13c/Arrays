# Arrays

Java utilities for creating, printing, searching, and transforming one- and
two-dimensional arrays.

## Packages

- `altamis.main` contains the reorganized API, split by responsibility:
  - `ArrayCreation` creates, populates, and copies arrays.
  - `ArrayPrinting` prints arrays and formats them as strings.
  - `ArraySearch` searches arrays and provides board-boundary and flood-fill
    helpers.
  - `ArrayTransform` swaps, reverses, shuffles, concatenates, and rotates
    arrays.
  - `Direction` specifies left or right rotation.
- `altamis.deprecated.ArraysHelper` contains the original, deprecated API.
  Use the utilities in `altamis.main` for new code.

For a single-class entry point to the reorganized API, use
`altamis.main.ArraysHelper`. It delegates to the focused utility classes, so
applications can import one class instead of importing each utility.

## Quick start

The following example creates an array, fills it with random integers from
`0` (inclusive) to `10` (exclusive), searches it, rotates it, and formats it:

```java
import altamis.main.ArraysHelper;
import altamis.main.Direction;

int[] values = ArraysHelper.newArrayInt(5);
ArraysHelper.populate(values, 0, 10);

int index = ArraysHelper.findFirst(values, 7);
ArraysHelper.rotate(values, 2, Direction.RIGHT);
System.out.println(ArraysHelper.toString(values));
```

The API also supports two-dimensional arrays. For example,
`ArraysHelper.upsideDown(matrix)` reverses the order of the rows, while
`ArraysHelper.findAll(matrix, value)` returns the row and column coordinates
of each match.

You can call the focused classes directly instead of the facade when you want
to group calls by responsibility:

```java
import altamis.main.ArrayCreation;
import altamis.main.ArraySearch;

int[] values = ArrayCreation.newArrayInt(5);
ArrayCreation.populate(values);
int[] matches = ArraySearch.findAll(values, 0);
```

## Build and test

The repository does not currently include a Maven or Gradle build. With JDK 17
or newer, compile the source and run the compatibility check from the
repository root:

```sh
mkdir -p out
javac -Xlint:all -d out src/altamis/deprecated/*.java src/altamis/main/*.java src/altamis/test/*.java
java -cp out altamis.test.ArrayCompatibilityTest
```

The compatibility check exercises the reorganized utility methods and the
`ArraysHelper` facade against the original `altamis.deprecated.ArraysHelper`
API. It compares deterministic results, mutations, and printed output;
randomized methods are invoked and their return types checked.

Generate API documentation for the reorganized API with:

```sh
javadoc -Xdoclint:all -d out/javadoc src/altamis/main/*.java
```
