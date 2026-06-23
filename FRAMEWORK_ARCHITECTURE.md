# NexusQA Automation Platform: Architectural Overview

## 1. Vision and Goals

The NexusQA Automation Platform is an enterprise-grade framework designed from the ground up to support scalable, maintainable, and reliable testing across multiple application layers. It is built not just as a scripting tool, but as a robust engineering solution that embodies modern software design principles.

**Core Capabilities:**
- **UI, API, and Database Testing:** Architected to support all layers of a modern application.
- **Parallel Execution:** Designed for speed and efficiency with thread-safe components.
- **CI/CD Integration:** Runs seamlessly in automated pipelines via Maven, with environment-driven configurations.
- **Extensibility:** Easily extendable to support new browsers, tools (like Playwright), and test types without major redesigns.

---

## 2. Core Architectural Principles

The framework is built on a foundation of industry-standard engineering principles to ensure it is clean, scalable, and easy for a team to maintain.

### 2.1. Separation of Concerns (SoC)

This is the single most important principle in the framework. We strictly separate different responsibilities into dedicated components.

- **Execution vs. Observability:**
  - **`BaseTest` (Execution):** Its only job is to manage the execution lifecycle of a test (e.g., creating and destroying the browser). It knows *nothing* about reporting or logging.
  - **`FrameworkListener` (Observability):** Its only job is to *observe* the test run and trigger actions based on outcomes (e.g., create reports, take screenshots on failure). It never interferes with the test's execution.

- **Data vs. Logic:**
  - **DTOs (`TestContext`, `DriverConfig`):** These are simple, immutable objects that only carry data.
  - **Managers/Factories (`DriverManager`, `DriverFactory`):** These classes contain the logic and operate on the data from DTOs.

### 2.2. SOLID Principles

- **S - Single Responsibility Principle:** Every class has one, and only one, reason to change.
  - `PropertyLoader` only loads files.
  - `DriverManager` only manages the `WebDriver` lifecycle.
  - `ChromeStrategy` only knows how to create a Chrome browser.

- **O - Open/Closed Principle:** The framework is open for extension, but closed for modification.
  - To support a new browser (e.g., Safari), we create a new `SafariStrategy` class. We do **not** modify the existing, working `DriverFactory`. This is the primary benefit of the **Strategy Pattern**.

- **D - Dependency Inversion Principle:** High-level modules do not depend on low-level modules; both depend on abstractions.
  - `BaseTest` does not call `new ChromeDriver()`. It depends on the `DriverFactory`, which in turn depends on the `BrowserStrategy` abstraction. This decouples the test logic from the concrete implementation of the browser.

---

## 3. Component Deep Dive

### 3.1. Driver Management (The Engine)

This is the heart of the framework, designed for thread safety and extensibility using a combination of the **Factory** and **Strategy** design patterns.

- **`DriverFactory` (The Orchestrator):**
  - A static utility that receives a request for a new driver.
  - Reads configuration from `ConfigManager` (browser type, execution mode).
  - Creates an immutable `DriverConfig` DTO.
  - Selects the correct `BrowserStrategy` (e.g., `ChromeStrategy`) using a `switch` statement.
  - Delegates the actual creation task to the strategy.

- **`BrowserStrategy` (The Contract):**
  - An interface that defines a single method: `createDriver(DriverConfig config)`.

- **`ChromeStrategy`, `FirefoxStrategy` (The Implementations):**
  - Each class implements the `BrowserStrategy` interface.
  - Contains all the specific logic for creating a single browser type (e.g., setting `ChromeOptions`).
  - Handles the logic for creating either a **local** driver (using `WebDriverManager`) or a **remote** driver for Selenium Grid.

- **`DriverManager` (The Thread-Safe Guardian):**
  - The most critical component for parallel execution.
  - Uses a `private static final ThreadLocal<WebDriver>` to ensure every test thread gets its own isolated `WebDriver` instance.
  - Provides static methods `getDriver()`, `setDriver()`, and `quitDriver()`.
  - The `quitDriver()` method is crucial, as it calls both `.quit()` on the driver and `.remove()` on the `ThreadLocal` to prevent memory leaks.

### 3.2. Context Management (The "Who, What, Where")

We use a multi-layered context model to separate suite-level data from test-level data.

- **`ExecutionContextHolder`:**
  - A simple, globally accessible holder for the single `ExecutionContext` object.
  - **`ExecutionContext` (DTO):** Created once per suite run. Holds the `runId`, `suiteStartTime`, and CI/CD metadata (`buildNumber`).

- **`TestContextManager`:**
  - A `ThreadLocal`-based manager for the `TestContext` object.
  - **`TestContext` (DTO):** Created once per test. Holds environmental metadata for that specific test run (`BrowserType`, `EnvironmentType`, OS, etc.).

This two-layer model ensures that reporting is consistent across the entire suite (`runId`) while also providing specific details about each test's environment.

### 3.3. Test Lifecycle (The Conductor)

- **`BaseTest` (The Execution Owner):**
  - An `abstract` class that all test classes must extend.
  - `@BeforeMethod`: Creates the `WebDriver` and the `TestContext`.
  - `@AfterMethod`: Contains a `finally` block to guarantee that `DriverManager.quitDriver()` is called, ensuring browsers are always closed. It also handles `softAssert.assertAll()`.

- **`FrameworkListener` (The Observability Owner):**
  - Implements TestNG's `ITestListener` and `ISuiteListener`.
  - `onStart`: Initializes the `ExecutionContext` and the `ExtentManager`.
  - `onTestStart`: Creates a new test entry in the report, enriching it with metadata from the context managers.
  - `onTestFailure`: Triggers screenshot capture and logs the failure in the report.
  - `onFinish`: Flushes the report to disk.

---

## 4. Design Patterns Used

- **Strategy Pattern:** Used for browser creation (`BrowserStrategy`). Allows for adding new browsers without changing existing code.
- **Factory Pattern:** Used by `DriverFactory` to orchestrate the creation process and select the correct strategy.
- **Singleton-like Holder:** Used by `ExecutionContextHolder` to provide a single, globally accessible point for suite-level context.
- **Facade Pattern:** `ConfigManager` acts as a simple facade for the complex process of loading and providing configuration properties.
- **Data Transfer Object (DTO):** `DriverConfig`, `TestContext`, and `ExecutionContext` are immutable DTOs used to pass data cleanly between layers.
- **ThreadLocal Pattern:** Used in `DriverManager` and `TestContextManager` to guarantee thread safety for parallel execution.

---

## 5. How to Run the Framework

The framework is designed to be run via Maven, making it ideal for CI/CD pipelines.

- **Run all tests:**
  ```sh
  mvn clean test
  ```

- **Run against a specific environment:**
  ```sh
  mvn clean test -Denv=uat
  ```

- **Run with headless mode:**
  ```sh
  mvn clean test -Dheadless=true
  ```

The results, including a detailed HTML report and screenshots for any failures, will be available in the `extent-reports/` and `screenshots/` directories.
