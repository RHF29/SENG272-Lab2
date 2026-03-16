# SENG 272 - Lab Assignment 2
## Software System Quality Evaluation with OOP & Collections

This project is a Java-based software quality evaluation tool developed according to ISO/IEC 25010 and ISO/IEC 25023 standards.

## Project Purpose
The aim of this project is to evaluate software systems by using quality characteristics and measurable metrics.

The system:
- stores ISO/IEC 25010 quality dimensions
- stores ISO/IEC 25023 metrics
- calculates metric scores between 1 and 5
- calculates dimension scores using weighted average
- calculates overall software quality score
- finds the weakest quality dimension
- prints a report to the console

## Technologies Used
- Java
- OOP
- ArrayList
- HashMap

## Classes
### Criterion.java
Represents a measurable ISO/IEC 25023 metric.
Stores:
- metric name
- weight
- direction
- min value
- max value
- unit
- measured value

Includes:
- calculateScore()

### QualityDimension.java
Represents an ISO/IEC 25010 quality characteristic.
Stores:
- name
- ISO code
- weight
- list of criteria

Includes:
- addCriterion()
- calculateDimensionScore()
- getQualityLabel()

### SWSystem.java
Represents a software system.
Stores:
- system name
- category
- version
- list of quality dimensions

Includes:
- addDimension()
- calculateOverallScore()
- findWeakestDimension()
- printReport()

### SWSystemData.java
Creates and returns the software system dataset using HashMap and ArrayList.

### Main.java
Loads the data, selects ShopSphere, sets test values, and prints the report.

## ISO/IEC 25010 Quality Characteristics Used
- Functional Suitability
- Reliability
- Performance Efficiency
- Maintainability

## ISO/IEC 25023 Metrics Used
- Functional Completeness Ratio
- Functional Correctness Ratio
- Availability Ratio
- Defect Density
- Response Time
- CPU Utilisation Ratio
- Test Coverage Ratio
- Cyclomatic Complexity

## Score Calculation
If higher values are better:

score = 1 + ((measuredValue - minValue) / (maxValue - minValue)) * 4

If lower values are better:

score = 5 - ((measuredValue - minValue) / (maxValue - minValue)) * 4

Scores are:
- clamped between 1 and 5
- rounded to the nearest 0.5

## Example System
The project evaluates the following software system:
- ShopSphere (Web, v3.2.1)

## Output
The program prints:
- metric values
- metric scores
- dimension scores
- quality labels
- overall score
- weakest dimension
- gap analysis

## Project Structure
```text
Lab2-sw-quality/
 ├── src/
 │   ├── Criterion.java
 │   ├── QualityDimension.java
 │   ├── SWSystem.java
 │   ├── SWSystemData.java
 │   └── Main.java
 ├── .gitignore
 └── README.md


## Author
Student project for SENG 272