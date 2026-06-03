/**
 * @(#)BMICalculator.java
 *
 *
 * @author 
 * @version 1.00 2022/11/23
 */

import java.util.*; //import java.util library
public class BMICalculator {

    public static void main(String[] Args) {
    	
    	//create a scanner object and decalaration
    	Scanner in = new Scanner(System.in); 
    	double value1, value2, a, num;
    	int i, quantity;
    	
    	//Heading
    	System.out.println("Welcome to the BMI calculator"); //output statement
    	System.out.println("Here you will be measuring your body fatness\n"); //output statement
    
        //input statement
    	System.out.println("Enter the number of people to be measured"); //prompt for number of people
    	quantity = in.nextInt(); 
    	
    	i = 1; //initialisatioin of i
    	do{
    	
    	//input statement
    	System.out.println("\nEnter your weight in kg"); //prompt for weight
    	value1 = in.nextDouble();
    	System.out.println("Enter your height in cm"); //prompt for height
    	value2 = in.nextDouble();
    	
    	a = bmi(value1, value2); //method call
    	
    	num = Math.round(a * 100.0) / 100.0; //Rounding the number to 2 decimal places
    	
    	display(num);
    	
    	//if statement
    	if(a >= 0 && a <= 18.5){
    		System.out.println("You are underweight. Eat more nutrien-rich foods\n\n"); //output statemenr
    	}else if(a >= 18.6 && a <= 25){
    		System.out.println("You are normal. Continue to eat healthily\n\n"); //output statement
    	}else if(a >= 25.1 && a <= 30){
    		System.out.println("You are overweight. Eat more healthy reduced-calorie diet and exercise regularly\n\n"); //output statement
    	}else if(a >= 30.1){
    		System.out.println("Your are obese! Eat healthily, do more exercise and please see the doctor for consulatation\n\n"); //output statement
    	}else{
    		System.out.println("error"); //output statement
    	}
    	
    	i = i + 1; //updating
    	}while (i <= quantity); //testing
    }
    
    //method definition
    public static double bmi(double num1, double num2){
    	double a, b, c; //declaration
    	a = num2 / 100; //to convert height from centimetre to metre
    	b = a * a; //to make it metre^2
    	c = num1 / b; //to divide the metre^2 with the weiht
    	return c; //return statement
    }
    
    public static void display(double num){
    	System.out.println("Your BMI is " + num);
    }
}