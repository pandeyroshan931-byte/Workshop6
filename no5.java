import java.util.Scanner;

/**
 * Write a description of class no5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no5
{
    public static void main(String[] args){
        
        String[] districts = {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
         System.out.println("Initial District List:");
        for (int i = 0; i < districts.length; i++) {
            System.out.println("District are  " + (i + 1) + districts[i]);
        }
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of districts");
        int n = input.nextInt();
        input.nextLine();
        String[] Districts = new String[n];
        System.out.println("Enter district names:");
        for (int i = 0; i < Districts.length; i++) {
            Districts[i] = input.next();
        }
        for (int i = 0; i < Districts.length; i++) {
            System.out.println("The list of district are :"+Districts[i]);

    }
}
}