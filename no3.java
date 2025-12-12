import java.util.Scanner;

/**
 * Write a description of class no3 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no3
{
    public static void main (String[] args){
     String[] students = {"Saroj", "Sushant", "Ujjwal", "Rabina", "Sandesh"};
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
        System.out.println(students[2]);
        students[4]= "Parrot";
        System.out.println("New students in index 4 is "+students[4]);
        Scanner input = new Scanner(System.in);
        for(int i =0;i<students.length;i++){
            students[i] = input.next();
        }
        
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }
    }

        
    }
    