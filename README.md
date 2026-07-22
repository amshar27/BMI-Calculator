# BMI Calculator

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)

A simple command-line **Body Mass Index (BMI) calculator** written in Java.

It can measure BMI for one or more people, rounds the result to 2 decimal
places, and prints a health category with simple advice
(underweight / normal / overweight / obese).

## How it works

For each person it asks for:
- **Weight** in kilograms (kg)
- **Height** in centimetres (cm)

and calculates BMI using:

```
BMI = weight (kg) / height (m)^2
```

## Requirements

- A Java Development Kit (JDK)

## Compile and run

```bash
javac BMICalculator.java
java BMICalculator
```

> **Note:** If your compiler (`javac`) is newer than your runtime (`java`),
> compile for the older runtime instead, e.g. for Java 8:
> ```bash
> javac --release 8 BMICalculator.java
> ```

## Example

```
Welcome to the BMI calculator
Here you will be measuring your body fatness

Enter the number of people to be measured
1

Enter your weight in kg
70
Enter your height in cm
175
Your BMI is 22.86
You are normal. Continue to eat healthily
```
