# Algorithms and Data Structures

A Java project developed as part of an Algorithms and Data Structures exam - spring 2026. The program compares sorting algorithms using alcohol values from red and white wine quality datasets.

## Authors

This project was developed together with one other student as part of the exam.

- Michelle (https://github.com/michellenguyeen)
- Braden (https://github.com/eBradenMcK)

## Features

- Read and combine data from CSV files.
- Remove duplicate values and shuffle the data.
- Sort values using Bubble Sort, Insertion Sort, Merge Sort, and Quick Sort.
- Compare different Quick Sort pivot strategies.
- Measure execution time and count selected algorithm operations.

## Technologies

Java and IntelliJ IDEA.

## Run Locally

Requires a Java Development Kit (JDK). The project was configured with JDK 25.

Open a terminal in the folder containing `src` and `data`, then run:

```bash
javac -d out src/*.java src/sorting/*.java
java -cp out Main
```

Keep both CSV files in the `data` folder.

## About

This project was developed as a group exam project.

This repository is shared as a portfolio project. External contributions are not currently being accepted.
