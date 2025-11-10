# JavaFX Sudoku Generator

A simple Sudoku GUI application built with **JavaFX** and **Maven**.

This project demonstrates:
- JavaFX UI programming  
- Sudoku generation with recursive backtracking  
- Running JavaFX apps using Maven or IntelliJ IDEA Community Edition  

---

## ✅ Features

- 9×9 Sudoku graphical grid  
- Random Sudoku puzzle generator  
- Backtracking algorithm  
- “Generate Sudoku” button  
- Clean package separation (`ui`, `logic`)  

---

## ✅ Project Structure

```
sudoku/
 ├── pom.xml
 └── src/main/java/com/coolcsn/sudoku
       ├── SudokuApp.java
       ├── logic/
       │     └── SudokuGenerator.java
       └── ui/
             └── SudokuGrid.java
```

---

## ✅ Requirements

- **JDK 17**
- **Maven 3.8+**
- **IntelliJ IDEA Community or Ultimate**

JavaFX is downloaded automatically by Maven.

---

## ✅ How to Run with Maven

Open a terminal in the project folder:

```sh
mvn clean compile
mvn javafx:run
```

The JavaFX GUI will open.

---

## ✅ How to Run in IntelliJ IDEA Community Edition

### 1. Open the project
`File → Open → select sudoku/`

### 2. Open Maven Tool Window  
Right sidebar → **Maven** icon

### 3. Run JavaFX

Navigate:

```
Maven →
  sudoku →
    Plugins →
      javafx →
        javafx:run
```

Double‑click `javafx:run`.

✅ The Sudoku window will appear.

---

## ✅ Maven `pom.xml` Configuration

```xml
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <javafx.version>21.0.3</javafx.version>
</properties>

<dependencies>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>${javafx.version}</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>${javafx.version}</version>
    </dependency>
</dependencies>

<build>
    <plugins>
        <plugin>
            <groupId>org.openjfx</groupId>
            <artifactId>javafx-maven-plugin</artifactId>
            <version>0.0.8</version>
            <configuration>
                <mainClass>com.coolcsn.sudoku.SudokuApp</mainClass>
            </configuration>
        </plugin>
    </plugins>
</build>
```

---

## ✅ Screenshot

(Add your GUI screenshot here.)

---

## ✅ License

MIT License — free to modify and use for teaching & academic purposes.

---

## ✅ Author

Stoyan Cheresharov  
Associate Professor  
Plovdiv University “Paisii Hilendarski”
