# Elevator Control System

A simple Java elevator simulation project. This repository contains a small multi-threaded elevator simulation with simple request handling, custom exceptions and console logging.

## Project layout

```
src/
  com/elevator/controller/    # ElevatorController, ElevatorRunnable
  com/elevator/exception/     # InvalidFloorException, OverloadException
  com/elevator/main/          # Main.java (entry point)
  com/elevator/model/         # Elevator, Request
  com/elevator/util/          # LogFileUtil
```

Compiled classes are written to `bin/` by the instructions below.

## Prerequisites

- JDK 11 or newer installed (javac/java on PATH). This project was compiled with a modern JDK (JDK 17+ / JDK 25 reported in local environment).

## Compilation

Build and run instructions use relative paths from the project root. Open a terminal in the project root (the directory that contains `src/` and `bin/`) and run the commands below.

Windows (cmd.exe)

```cmd
:: From project root
if not exist bin mkdir bin
:: Compile starting from Main; the compiler will find other sources under src
javac -d bin -sourcepath src src\com\elevator\main\Main.java
:: Run the program
java -cp bin com.elevator.main.Main
```

Windows (PowerShell)

```powershell
# From project root
if (-not (Test-Path -Path bin)) { New-Item -ItemType Directory -Path bin }
# Compile starting from Main; javac will compile other sources found under src
javac -d bin -sourcepath src src\com\elevator\main\Main.java
# Run the program
java -cp bin com.elevator.main.Main
```

Compile every .java (explicit two-step, works in both shells)

cmd.exe (from project root)

```cmd
dir /s /b "src\*.java" > sources.txt
javac -d bin @sources.txt
```

PowerShell (from project root)

```powershell
Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Out-File -Encoding ascii sources.txt
cmd /c "javac -d bin @sources.txt"
```

Helpful notes

- Always run these commands from the project root (the folder that contains `src/`).
- If your project path contains spaces, keep quotes around any full paths you pass to commands. The examples above use relative paths so quoting the working directory is not required when you open the terminal in the project root.
- If `java` reports "Could not find or load main class", confirm `bin\\com\\elevator\\main\\Main.class` exists and you used `-cp bin` when running.
- To clean compiled classes, delete the `bin` directory and re-run compilation.

## Notes / Recent fixes

- During compilation the compiler reported an error in `ElevatorRunnable.java` ("exception OverloadException is never thrown in body of corresponding try statement").
- I fixed this by catching `OverloadException` locally around the call to `boardPassengers(...)`, and leaving `InvalidFloorException` handled by the outer try/catch. The change is small and keeps behavior the same while satisfying the compiler.

Files edited:
- `src/com/elevator/controller/ElevatorRunnable.java` — added a local try/catch for `boardPassengers(5)`.

## Troubleshooting

- If `javac` complains about not finding files, ensure you run commands from the project root and quote paths that contain spaces.
- If `java` fails with "Could not find or load main class", verify the `bin` directory has the proper package directories (e.g. `bin\com\elevator\main\Main.class`) and use `-cp bin` when running.

## Next steps / suggestions

- Add a small shutdown mechanism for `Main` (e.g., run for N seconds then interrupt elevator threads) to make runs non-interactive.
- Add unit tests for `Elevator` (boardPassengers, validateFloor) and for request handling.
- Wire `LogFileUtil` to write logs to a file if you want persistent logs instead of console-only.

If you want, I can also add a sample test driver that enqueues deterministic requests so you can observe repeatable behavior.

---
Generated: October 27, 2025
