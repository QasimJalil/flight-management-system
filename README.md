# Flight Management System — Passenger Check-In

Java Swing desktop application for airline passenger check-in: passenger registration, baggage weight and excess-charge calculation, age-based fare logic, and persistence of passenger records to file.

**Level 1 Group Project — Brunel University London, 2023.**

---

## Attribution

This was a **team project**. The component published here is the **passenger check-in module, which I built** — the GUI, the calculation logic, and the file-writing layer:

| File | Purpose |
|---|---|
| `src/PassengerGUI.java` | Main check-in interface — passenger details, class selection, baggage entry, validation |
| `src/Calculations.java` | Fare and excess-baggage calculation |
| `src/WeightWindow.java` | Baggage weight entry and excess-weight charge dialog |
| `src/WritetoFile.java` | Writes completed passenger records to persistent storage |
| `src/MainClass.java` | Application entry point |

This is the **final submitted version** (31 March 2023). An earlier mid-March snapshot exists in a separate private repository; that copy predates the final date-of-birth handling fix and roughly twelve days of subsequent work, so this repository is the authoritative one.

## Features

- Passenger registration with field validation
- Travel class selection with class-dependent baggage allowance
- Baggage weight capture with automatic excess-weight charging
- Date-of-birth entry and age-derived fare logic
- Randomised ticket number generation
- Passenger records written to file for retrieval
- JUnit tests for the calculation layer

## Stack

Java · Swing · JGoodies Forms / Looks · JCalendar · JUnit 4

## Running it

Requires a JDK (8 or later) and the bundled libraries in `lib/`.

```bash
# compile
javac -cp "lib/*" -d out src/*.java

# copy resources the GUI loads at runtime
cp src/*.png src/*.jpg out/

# run
java -cp "out:lib/*" MainClass
```

Or import into Eclipse and add everything in `lib/` to the build path.

## Repository contents

```
src/    Java sources plus GUI image resources
lib/    Runtime dependencies (JGoodies, JCalendar, JUnit)
```

Passenger records written at runtime, compiled `.class` output and Eclipse workspace metadata are gitignored.

---

**Qasim Jalil** — BSc Business Computing (First Class), Brunel University London
[github.com/QasimJalil](https://github.com/QasimJalil)
