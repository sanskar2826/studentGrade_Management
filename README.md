# Student Result & Grade Management System

![Java](https://img.shields.io/badge/Java-11%2B-orange?logo=openjdk&logoColor=white)
![Dependencies](https://img.shields.io/badge/dependencies-none-brightgreen)
![Interface](https://img.shields.io/badge/interface-console-blue)
![Storage](https://img.shields.io/badge/storage-CSV-lightgrey)

A console-based Java application for managing students, courses, marks, grades, GPA and rankings in an institution. Built with plain Java (no external libraries) and a clean layered design, so the storage or the interface can be swapped out later (for example MySQL or a Spring Boot REST API).

**Developer:** Sanskar Rai

---

## Table of Contents
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
- [Usage Walkthrough](#usage-walkthrough)
- [Grading Rules](#grading-rules)
- [Project Structure](#project-structure)
- [Data Storage](#data-storage)
- [Testing](#testing)
- [Future Improvements](#future-improvements)
- [Author](#author)

---

## Features

| Area | Capabilities |
|------|--------------|
| **Students** | Add, update, delete, list and search by ID, name or department |
| **Courses** | Add, delete and list courses with credits and maximum marks |
| **Marks** | Enter, update or remove marks, validated against each course's maximum |
| **Grading** | Automatic grade and grade points on a 10-point scale |
| **GPA** | Credit-weighted GPA and overall percentage per student |
| **Reports** | Printable report card, export to a text file, course statistics, rank list, backlog list |
| **Persistence** | Every change is saved automatically to CSV files |
| **Validation** | Duplicate IDs, out-of-range marks, unknown students or courses and bad input are handled with clear messages |

## Tech Stack

- **Language:** Java 11 or newer
- **Storage:** CSV files (via `java.nio.file`)
- **Build:** plain `javac`, no Maven or Gradle needed
- **Testing:** dependency-free self-test class

## Getting Started

### Prerequisites
A JDK, version 11 or higher. Check with:
```bash
javac -version
```
If it is missing, install Temurin JDK 17 or 21 from [adoptium.net](https://adoptium.net).

### Clone
```bash
git clone https://github.com/<your-username>/student-result-system.git
cd student-result-system
```

### Build and run

**Windows**
```bat
build.bat run
```

**Linux / macOS**
```bash
chmod +x build.sh run.sh
./build.sh
./run.sh
```

**Manual (any OS)**
```bash
mkdir out
javac -d out $(find src test -name "*.java")
java -cp out com.institution.Main
```

> Run the app from the project folder so the `data` and `reports` folders are created inside it.

To use a different data folder, pass it as an argument:
```bash
java -cp out com.institution.Main mydata
```

### Run in an IDE
Open the folder in IntelliJ IDEA, Eclipse or VS Code, mark `src` as the source root, and run `com.institution.Main`.

## Usage Walkthrough

```
=== Student Result & Grade Management System ===

MAIN MENU
  1. Students
  2. Courses
  3. Marks
  4. Reports
  5. Load sample data
  0. Exit
```

1. Choose **5** to load sample data (5 students, 4 courses).
2. Choose **4 → 4** to see the rank list.
3. Choose **4 → 1** and enter `CS103` to see a report card.
4. Choose **1 → 1** to add your own student, then **3 → 1** to enter marks.
5. Choose **4 → 2** to export a report card to the `reports` folder.

### Sample rank list
```
Rank  ID         Name                      GPA  Overall Status
--------------------------------------------------------------
1     CS102      Diya Mehta               9.46    88.3% PASS
2     CS101      Aarav Sharma             9.08    85.4% PASS
3     CS105      Kabir Singh              7.00    62.6% PASS
4     CS103      Rohan Verma              6.08    56.0% PASS
5     CS104      Ishita Jain              5.31    60.3% FAIL
```

### Sample report card
```
====================================================================
                        STUDENT REPORT CARD
====================================================================
 Name       : Rohan Verma
 Roll No.   : CS103
 Department : CSE        Semester : 5
--------------------------------------------------------------------
 Code     Course                      Cr     Marks       % Grade  GP
--------------------------------------------------------------------
 CS501    Data Structures              4   56/100    56.0%     B   6
 CS502    Database Systems             4   48/100    48.0%     C   5
 CS503    Operating Systems            3   62/100    62.0%    B+   7
 CS504    Java Programming Lab         2   30/50     60.0%    B+   7
--------------------------------------------------------------------
 GPA : 6.08 / 10     Overall : 56.0%     Credits earned : 13
 Result : PASS
====================================================================
```

## Grading Rules

Percentage = marks obtained / course maximum marks × 100. The pass mark is 40%.

| Percentage | Grade | Points |
|-----------|-------|--------|
| 90 and above | O | 10 |
| 80 – 89.99 | A+ | 9 |
| 70 – 79.99 | A | 8 |
| 60 – 69.99 | B+ | 7 |
| 50 – 59.99 | B | 6 |
| 40 – 49.99 | C | 5 |
| Below 40 | F | 0 (fail / backlog) |

- **GPA** = Σ(credits × grade points) / Σ(credits), on a 10-point scale.
- **Ranking** is by GPA, then overall percentage. Ties share a rank.
- A student is **PASS** only if every recorded subject is passed.

To change the scale or pass mark, edit `src/com/institution/model/Grade.java`.

## Project Structure

```
student-result-system/
├── src/com/institution/
│   ├── Main.java                 # entry point
│   ├── model/
│   │   ├── Student.java
│   │   ├── Course.java
│   │   ├── Result.java
│   │   └── Grade.java            # grading scale
│   ├── repo/
│   │   └── DataStore.java        # in-memory records + CSV persistence
│   ├── service/
│   │   ├── ResultService.java    # validation, GPA, statistics, ranking, report cards
│   │   └── SampleData.java       # demo data
│   └── ui/
│       └── ConsoleApp.java       # menus and input handling
├── test/com/institution/
│   └── SelfTest.java
├── build.sh
├── build.bat
├── run.sh
└── README.md
```

**Design:** the UI only talks to `ResultService`, and the service only talks to `DataStore`. Replacing the console with a REST controller, or the CSV files with a database, does not require changing the grading logic.

## Data Storage

Records are written after every change to the `data/` folder:

| File | Columns |
|------|---------|
| `students.csv` | id, name, department, semester |
| `courses.csv` | code, name, credits, maxMarks |
| `results.csv` | studentId, courseCode, marks |

The files open directly in Excel. Writes go to a temporary file first and are then swapped in, so a crash cannot leave a half-written file. Commas inside names are replaced with spaces when saving. Exported report cards are saved as `reports/<StudentID>_report.txt`.

## Testing

```bash
java -cp out com.institution.SelfTest
```

Expected output:
```
All 31 checks passed.
```

The tests cover grade boundaries, GPA calculation, ranking, course statistics, input validation, cascading deletes and saving then reloading data.

## Future Improvements

- Replace CSV storage with a JDBC / MySQL implementation of `DataStore`
- Add a Spring Boot REST API on top of `ResultService`
- Per-semester GPA and cumulative CGPA
- Grace marks and re-exam handling
- Login with admin, faculty and student roles
- PDF export of report cards

## Author

**Sanskar Rai**

Developer of this project. Feel free to open an issue or a pull request with suggestions.
