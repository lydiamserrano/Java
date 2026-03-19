    // This program calculates a patient’s BMI and determines the insurance payment category

import java.util.Scanner; // reads user input
import java.util.ArrayList; // dynamic array to store patient objects
import java.util.InputMismatchException; // handles invalid input exceptions
import java.io.FileWriter; // writes to a file
import java.io.BufferedWriter; // buffers the file writing for efficiency
import java.io.IOException; // handles input/output exceptions
import java.util.Queue; // interface for the queue data structure
import java.util.LinkedList; // implementation of the queue using a linked list

// Interface
interface Patient {
    double calculateBMI();
    String determineBMICategory();
    String determineInsuranceCategory();
}

// Pt class that implements the interface
class Pt implements Patient {
    private String name;
    private String birthdate;
    private double weightLbs;
    private double heightIn;

    // Constructor
    public Pt(String name, String birthdate, double weightLbs, double heightIn) {
        this.name = name;
        this.birthdate = birthdate;
        this.weightLbs = weightLbs;
        this.heightIn = heightIn;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getBirthdate() {
        return birthdate;
    }

    public double getWeightLbs() {
        return weightLbs;
    }

    public double getHeightIn() {
        return heightIn;
    }

    @Override
    public double calculateBMI() {
        return (weightLbs * 703) / (heightIn * heightIn);
    }

    @Override
    public String determineBMICategory() {
        double bmi = calculateBMI();

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi <= 24.9) {
            return "Normal";
        } else if (bmi <= 29.9) {
            return "Overweight";
        } else {
            return "Obesity";
        }
    }

    @Override
    public String determineInsuranceCategory() {
        String bmiCategory = determineBMICategory();

        if (bmiCategory.equals("Underweight") || bmiCategory.equals("Normal")) {
            return "Low";
        } else if (bmiCategory.equals("Overweight")) {
            return "High";
        } else {
            return "Highest";
        }
    }
}

// Main class
public class InsuranceBMICategory {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("patients.txt"));

            Queue<String> patientQueue = new LinkedList<>(); // queue to store patient names for FIFO processing

            ArrayList<Pt> patients = new ArrayList<>(); // dynamic list to store patients

         // Keep asking for patients until user enters 'q'
         while (true) {
        try {
         System.out.println("\nEnter patient information (or type 'q' to quit)");

        System.out.print("Enter patient name: ");
        String name = input.nextLine();

        // Stop condition
        if (name.equalsIgnoreCase("q")) {
            break;
        }

        System.out.print("Enter birthdate (MM/DD/YYYY): ");
        String birthdate = input.nextLine();

        if (!birthdate.contains("/") ||
            birthdate.length() != 10 ||
            birthdate.charAt(2) != '/' ||
            birthdate.charAt(5) != '/') {
            throw new IllegalArgumentException(
                "Birthdate must be in MM/DD/YYYY format with slashes.");
        }

        System.out.print("Enter weight in pounds (lbs): ");
        double weightLbs = input.nextDouble();

        if (weightLbs <= 0) {
            throw new IllegalArgumentException("Weight must be a positive number.");
        }

        System.out.print("Enter height in inches (in): ");
        double heightIn = input.nextDouble();

        if (heightIn <= 0) {
            throw new IllegalArgumentException("Height must be a positive number.");
        }

        input.nextLine(); // clear buffer

        Pt patient = new Pt(name, birthdate, weightLbs, heightIn);

        patients.add(patient);       // store patient
        patientQueue.add(name);      // enqueue patient name into the queue

    } catch (InputMismatchException e) {
        System.out.println("Error: Please enter numeric values.");
        input.nextLine();
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    }
}



            // Loop to calculate BMI and insurance category for each patient
            for (Pt patient : patients) {

                double bmi = patient.calculateBMI();
                String bmiCategory = patient.determineBMICategory();
                String insuranceCategory = patient.determineInsuranceCategory();

                System.out.println("\n----- Insurance BMI Report -----");
                System.out.println("Patient Name: " + patient.getName());
                System.out.println("Birthdate: " + patient.getBirthdate());
                System.out.printf("BMI Score: %.2f%n", bmi);
                System.out.println("BMI Category: " + bmiCategory);
                System.out.println("Insurance Payment Category: " + insuranceCategory);

                writer.write("Patient Name: " + patient.getName());
                writer.newLine();
                writer.write("Birthdate: " + patient.getBirthdate());
                writer.newLine();
                writer.write(String.format("BMI Score: %.2f", bmi));
                writer.newLine();
                writer.write("BMI Category: " + bmiCategory);
                writer.newLine();
                writer.write("Insurance Payment Category: " + insuranceCategory);
                writer.newLine();
                writer.write("-----------------------------------");
                writer.newLine();
            }

            writer.close();

            System.out.println("\n--- Processing Patient Queue (FIFO) ---");

            while (!patientQueue.isEmpty()) { // loop until the queue is empty
              String nextPatient = patientQueue.remove(); // dequeue patient name from the front of the queue
              System.out.println("Processing patient: " + nextPatient);
}

        } catch (IOException e) {
            System.out.println("Error: Unable to write to file.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid number entered.");
        } finally {
            input.close();
            System.out.println("\nProgram finished.");
        }
    }
}

