# Lab 08: Get Methodical

Builds the SafeInput input-validation class and uses it in small programs.

Java coursework from my university programming class.

## Programs

- **`SafeInput`**: The helper class itself (see below). Not run directly.
- **`DevTest`**: Exercises every SafeInput method in turn.
- **`GetUserName`**: Asks for a first and last name.
- **`FavNumbers`**: Asks for a favorite integer and a favorite double.
- **`BirthDateTime`**: Asks for a birth year, month, day, hour and minute with range checks.
- **`CheckOut`**: Adds up item prices ($0.50 to $10.00 each) until you answer no to "Do you have more items?"
- **`CtoFTableDisplay`**: Prints a Celsius to Fahrenheit table from -100 to 100 using a `CtoF` method.
- **`PrettyHeader`**: Prints a centered message in a banner.
- **`Reggie`**: Validates input with regular expressions: SSN format, a UC student M number and a menu choice.

## Run it

Needs a JDK (compiled and tested with JDK 25) and nothing else. From the repository root:

```bash
javac -d out src/*.java
java -cp out DevTest
```

Replace `DevTest` with any class listed above to run a different program.

## Notes

- `SafeInput.java` is a reusable input-validation helper (`getNonZeroLenString`, `getInt`, `getDouble`, `getRangedInt`, `getRangedDouble`, `getYNConfirm`, `getRegExString`, `prettyHeader`). It was written in Lab 08 and is copied into the later labs that need it.
