package Ex6_Array;

import java.util.Scanner;

public class Practice_test {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner (System.in);
        double number ; 
        double temp = 0;
        int index = 0 , count = 0 ;
        int[] numbers = new int[10];
        for(int i = 0  ; i < numbers.length ; i++)
        {
            System.out.println("Enter Day "+ (i+1) + " Everage temperature : ");
            number = keyboard.nextInt();
            numbers[i] = (int) number;
            temp += number;
            index+=1;
        }
        System.out.println("The average temperature is : "+temp/index);
        for(int i = 0 ; i < numbers.length ; i++)
        {
            
            if(numbers[i]>temp/index)
            {
                count += 1;
            }
        }
        System.out.println("The amount of temperature higher than average temperature is : " + count);

    }
}
