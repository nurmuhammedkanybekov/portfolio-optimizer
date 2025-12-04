
-----

### File: `README.md`

````markdown
# Investment Portfolio Optimization System

## Project Overview
This repository contains a hybrid software system designed to analyze historical financial data and generate optimal asset allocation strategies. It integrates a **Java-based** application layer for object-oriented data management with a **Python-based** analytics engine for statistical modeling and visualization.

The system implements Modern Portfolio Theory (MPT) principles, utilizing Monte Carlo simulations to calculate the Efficient Frontier and identify the portfolio with the maximum Sharpe Ratio (risk-adjusted return).

## Technical Architecture

The solution is architected as a polyglot application, leveraging the strengths of specific technologies for distinct layers:

* **Application Logic (Java 17):** Handles data ingestion, object modeling, and process orchestration.
* **Persistence (SQLite):** Provides a lightweight, relational storage mechanism for structured asset data.
* **Analytics Engine (Python 3):** Performs numerical computing and data visualization using the SciPy stack.

### Technology Stack
* **Java:** JDK 17, JDBC, OpenCSV
* **Python:** Pandas, NumPy, Matplotlib, yfinance
* **Database:** SQLite 3
* **Build Tool:** Apache Maven

## System Workflow

1.  **Data Ingestion:** The Java application reads raw financial data (ticker, price, expected return, risk) from CSV format.
2.  **Object Modeling:** Data is parsed into strongly-typed `Asset` objects to ensure data integrity.
3.  **Persistence:** Assets are normalized and stored in the SQLite database to decouple the application from the raw data source.
4.  **Optimization:** The Java application invokes a Python subprocess that:
    * Connects to the shared database.
    * Retrieves historical performance data.
    * Executes 5,000 Monte Carlo simulations to model various asset weight distributions.
    * Calculates the annualized return, volatility, and Sharpe Ratio for each simulation.
5.  **Visualization:** The system generates an Efficient Frontier chart (`efficient_frontier.png`), visually identifying the optimal risk/reward profile.

## Installation and Execution

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* Python 3.10 or higher
* Maven 3.6 or higher

### Setup Instructions

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/nurmuhammedkanybekov/portfolio-optimizer.git](https://github.com/nurmuhammedkanybekov/portfolio-optimizer.git)
    cd portfolio-optimizer
    ```

2.  **Initialize the Python Environment:**
    It is recommended to use a virtual environment to manage dependencies.
    ```bash
    python3 -m venv venv
    source venv/bin/activate
    pip install -r requirements.txt
    ```

3.  **Build and Run the Application:**
    Use Maven to compile the Java source and execute the main class.
    ```bash
    mvn clean compile exec:java -Dexec.mainClass="com.student.portfolio.Main"
    ```

## Outputs
Upon successful execution, the system provides:
1.  **Console Report:** A summary of the optimal portfolio allocation (percentage weight per asset).
2.  **Visual Artifact:** An `efficient_frontier.png` file generated in the scripts directory, plotting volatility against expected returns.

## Author
**Nurmuhammed**
Java Developer & Data Analyst
````

### Final Step: Push to GitHub

Don't forget to push this documentation to your repository to finalize the project:

```bash
git add README.md
git commit -m "Update documentation to professional standard"
git push
```
