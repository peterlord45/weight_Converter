import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // this is a weight conversion program
        //what we need to do
        // declare variables
        // welcome message
        // prompt user choice
        // option 1 convert LBS to KGS
        // option 2 convert KGS to LBS
        // else print not a valid choice

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("WEIGHT CONVERSION PROGRAM");
        System.out.println("Please choose the following:");
        System.out.println("(1) Convert lbs to kgs");
        System.out.println("(2) Convert kgs to lbs");

        System.out.print("Choose an option: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.printf("the new weight in kgs is: %.2f" , newWeight);
        }
        else if (choice == 2){
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("the new weight in kgs is: %.2f" , newWeight);
        }
        else{
            System.out.println(choice + " is not a valid choice");
        }

        scanner.close();

    }
}