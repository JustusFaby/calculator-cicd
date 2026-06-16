# Calculator CI/CD Demo

A production-ready Java project demonstrating **CI/CD best practices** using GitHub Actions, Maven, and JUnit 5.

The project uses **Java 17** source compatibility and includes the **Maven Wrapper** (`mvnw`) so no pre-installed Maven is required. The CI pipeline runs on **JDK 21** (Temurin), which is fully backward-compatible with Java 17 bytecode.

---

## 📋 Table of Contents

- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [How to Run Locally](#-how-to-run-locally)
- [How the CI/CD Pipeline Works](#-how-the-cicd-pipeline-works)
- [How JUnit Tests Are Executed](#-how-junit-tests-are-executed)
- [Technologies Used](#-technologies-used)

---

## 📁 Project Structure

```
calculator-cicd/
├── .github/
│   └── workflows/
│       └── ci.yml                 # GitHub Actions CI/CD pipeline
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── calculator/
│   │               └── Calculator.java       # Main application class
│   └── test/
│       └── java/
│           └── com/
│               └── calculator/
│                   └── CalculatorTest.java    # JUnit 5 test suite
├── mvnw                           # Maven Wrapper (Unix/macOS/CI)
├── mvnw.cmd                       # Maven Wrapper (Windows)
├── .mvn/
│   └── wrapper/
│       ├── maven-wrapper.jar      # Maven Wrapper bootstrap JAR
│       └── maven-wrapper.properties  # Maven distribution URL
├── pom.xml                        # Maven project configuration
└── README.md                      # This file
```

| File | Purpose |
|------|---------|
| `pom.xml` | Maven configuration: dependencies (JUnit 5), plugins (Surefire, Compiler), and Java 21 settings |
| `Calculator.java` | Application class with `add`, `subtract`, `multiply`, and `divide` methods |
| `CalculatorTest.java` | Comprehensive JUnit 5 test suite with 40+ test cases |
| `ci.yml` | GitHub Actions workflow for automated testing and building |

---

## ✅ Prerequisites

- **Java 17+** (JDK) — [Download Eclipse Temurin](https://adoptium.net/)
- **Git** — [Download Git](https://git-scm.com/)

> **Note:** Maven is **not required** — the included Maven Wrapper (`mvnw` / `mvnw.cmd`) automatically downloads and uses Maven 3.9.9.

Verify your installation:

```bash
java -version    # Should show version 17.x or higher
```

---

## 🚀 How to Run Locally

### 1. Clone the Repository

```bash
git clone https://github.com/<your-username>/calculator-cicd.git
cd calculator-cicd
```

### 2. Run All Tests

```bash
# Linux / macOS / CI
./mvnw clean test

# Windows
.\mvnw.cmd clean test
```

This will:
- Clean previous build artifacts
- Compile the source code
- Compile the test code
- Execute all JUnit 5 tests
- Generate test reports in `target/surefire-reports/`

### 3. Build the Project

```bash
# Linux / macOS / CI
./mvnw clean package

# Windows
.\mvnw.cmd clean package
```

This runs all tests and then packages the application into a JAR:

```
target/calculator-cicd-1.0.0.jar
```

### 4. Run the Application

```bash
java -jar target/calculator-cicd-1.0.0.jar
```

Expected output:

```
=== Calculator CI/CD Demo ===

Addition:       20.00 + 5.00 = 25.00
Subtraction:    20.00 - 5.00 = 15.00
Multiplication: 20.00 × 5.00 = 100.00
Division:       20.00 ÷ 5.00 = 4.00

All operations completed successfully!
```

---

## 🔄 How the CI/CD Pipeline Works

The CI/CD pipeline is defined in [`.github/workflows/ci.yml`](.github/workflows/ci.yml) and runs automatically on GitHub Actions.

### Triggers

| Event | Condition | Purpose |
|-------|-----------|---------|
| `push` | To `main` branch | Validate code after merging |
| `pull_request` | Targeting `main` | Validate code before merging |

### Pipeline Stages

```
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│  1. Checkout  │───▶│ 2. Setup JDK │───▶│  3. Cache    │
│  Source Code  │    │   21 Temurin │    │  Maven Deps  │
└──────────────┘    └──────────────┘    └──────────────┘
                                              │
                                              ▼
┌──────────────┐    ┌──────────────┐    ┌──────────────┐
│ 6. Upload    │◀───│ 5. Package   │◀───│  4. Run      │
│  JAR Artifact│    │  JAR File    │    │  mvn test    │
└──────────────┘    └──────────────┘    └──────────────┘
                                              │
                                              ▼
                                        ┌──────────────┐
                                        │ Upload Test  │
                                        │   Reports    │
                                        └──────────────┘
```

### Detailed Steps

1. **Checkout** — Clones the repository using `actions/checkout@v4`
2. **Set up JDK 21** — Installs Eclipse Temurin JDK 21 using `actions/setup-java@v4`
3. **Cache Maven Dependencies** — Caches `~/.m2/repository` using `actions/cache@v4`, keyed by `pom.xml` hash
4. **Run Tests** — Executes `mvn clean test`; **pipeline fails if any test fails**
5. **Upload Test Reports** — Publishes Surefire reports as artifacts (even on failure)
6. **Package JAR** — Runs `mvn package -DskipTests` to create the distributable JAR
7. **Upload JAR** — Publishes the built JAR as a downloadable artifact

### Failure Behavior

If **any JUnit test fails**, the pipeline:
- ❌ Marks the workflow run as **failed**
- ❌ **Skips** the package and JAR upload steps
- ✅ **Still uploads** test reports (for debugging)
- ❌ **Blocks** the pull request from merging (if branch protection rules are configured)

---

## 🧪 How JUnit Tests Are Executed

### Test Framework

Tests are written using **JUnit 5 (Jupiter)** and executed by the **Maven Surefire Plugin** during the `test` phase.

### Test Organization

Tests are organized using JUnit 5's `@Nested` classes for clear grouping:

```
CalculatorTest
├── AdditionTests          (8 tests)
│   ├── Positive numbers
│   ├── Negative numbers
│   ├── Zero (identity property)
│   ├── Floating-point decimals
│   ├── Large numbers
│   └── Parameterized tests
├── SubtractionTests       (7 tests)
│   ├── Basic subtraction
│   ├── Larger from smaller
│   ├── Double negation
│   ├── Same number (= 0)
│   └── Parameterized tests
├── MultiplicationTests    (8 tests)
│   ├── Positive × Positive
│   ├── Positive × Negative
│   ├── Negative × Negative
│   ├── Multiply by zero
│   ├── Multiply by one (identity)
│   └── Parameterized tests
├── DivisionTests          (11 tests)
│   ├── Basic division
│   ├── Division by zero (exception)
│   ├── Zero ÷ Zero (exception)
│   ├── Fractional results
│   └── Parameterized tests
└── CrossOperationTests    (6 tests)
    ├── Add then subtract identity
    ├── Multiply then divide identity
    ├── Chained operations
    ├── Commutative property
    └── Distributive property
```

### JUnit 5 Features Used

| Feature | Purpose |
|---------|---------|
| `@Test` | Marks a method as a test case |
| `@DisplayName` | Human-readable test descriptions |
| `@Nested` | Groups related tests into inner classes |
| `@BeforeEach` | Sets up fresh test fixtures before each test |
| `@ParameterizedTest` | Runs the same test with different inputs |
| `@CsvSource` | Provides inline CSV data for parameterized tests |
| `assertEquals()` | Asserts expected vs. actual values |
| `assertThrows()` | Asserts that an exception is thrown |

### Test Reports

After running `mvn clean test`, reports are generated in:

```
target/surefire-reports/
├── TEST-com.calculator.CalculatorTest.xml    # Machine-readable (XML)
└── com.calculator.CalculatorTest.txt          # Human-readable (TXT)
```

---

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 (source) / 21 (CI) | Programming language (LTS releases) |
| Maven | 3.9+ | Build automation and dependency management |
| JUnit 5 | 5.11.4 | Unit testing framework |
| Maven Surefire | 3.5.2 | Test execution and reporting plugin |
| GitHub Actions | — | CI/CD automation platform |
| Eclipse Temurin | 21 | JDK distribution for CI builds |

---

## 📄 License

This project is provided as-is for educational and demonstration purposes.
