## Temperature Converter (Java Swing)

Simple GUI application to convert between Celsius, Fahrenheit, and Kelvin. Built with Java Swing.

### Requirements
- Java 17+ (works with Java 11+, adjust `--release` flag in `build.ps1` if needed)

### Project Structure
```
javaproject/
  ├─ src/
  │  └─ com/akshit/tempconverter/
  │     ├─ Main.java
  │     ├─ TemperatureConverter.java
  │     └─ ui/TemperatureConverterFrame.java
  ├─ build.ps1
  ├─ run.ps1
  └─ README.md
```

### Build (Windows PowerShell)
Run in this folder:
```powershell
./build.ps1
```
This compiles sources into `out/` and produces `temp-converter.jar`.

### Run
```powershell
./run.ps1
```
or
```powershell
java -jar .\temp-converter.jar
```

### Features
- Convert between Celsius, Fahrenheit, Kelvin
- Swap units
- Input validation with helpful messages
- Conversion history with clear button

### Notes
- Uses system look-and-feel.
- Decimal results are formatted to up to 3 decimal places.


