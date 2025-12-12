import java.util.Scanner;

/**
 * Write a description of class no4 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no4
{
    public static void main(String[] args) {
        int[] num ={10,20,30,40,50};
        int sum = 0;
        int avg =0;
        
        for (int i=0;i<num.length;i++)
        {
            System.out.println(num[i]);
            sum = sum +num[i];
            System.out.println(sum);
            avg = sum/num.length;
            System.out.println(avg);
            int high =num[0];
            int low = num[0];
            if(num[i]>high){
                high= num[i];
            }
            if(num[i]<low)
            {
                low = num[i];
            }
            System.out.println("highest number "+high);
            System.out.println("lowest number "+low);
            Scanner input =new Scanner(System.in);
            System.out.print("Enter number of subjects ");
            int n = input.nextInt();           
            int[] b = new int[n];
            
            for (int j =0; j < b.length; j++) {
            System.out.println("Value at index " +i);
            b[i] = input.nextInt();
            System.out.println(b[i]);
           
            
        }
           for (int j =0; j < b.length; j++) {
               System.out.println("the value are "+b[i]);
        
   }
}
}
}