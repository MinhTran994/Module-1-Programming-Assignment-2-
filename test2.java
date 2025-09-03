import java.util.Scanner;
//MINH TRAN
//Module 1 Programming Assignment (2)
public class test2 {
    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a credit card number: ");
        long number = input.nextLong();
        input.close();

        if (isValid(number)) {
            System.out.println(number + " is valid");
        } else {
            System.out.println(number + " is invalid");
        }
    }

    
    public static boolean isValid(long number) 
    {
        int size = getSize(number);
        //13-16
        if (size < 13 || size > 16) return false;
        //Check prefix
        if (!(prefixMatched(number, 4) || 
              prefixMatched(number, 5) ||
              prefixMatched(number, 37) ||
              prefixMatched(number, 6))) {
            return false;
        }
        //Check Luhn sum
        int sum = sumOfDoubleEvenPlace(number) + sumOfOddPlace(number);
        return sum % 10 == 0;
    }



    public static int getDigit(int number) 
    {
        if (number < 10) 
        {
            return number;
        }
        //if number>10. do sum 
        return number / 10 + number % 10;
    }


    // /10 removes last digit, /100 removes 2 digits
    public static int sumOfDoubleEvenPlace(long number) 
    {
        int sum = 0;
        long n = number;
        n /= 10;
        while (n > 0) {
            int digit = (int)(n % 10);
            sum += getDigit(digit * 2);
            n /= 100;//remove 2 digits
        }
        return sum;
    }

   
    
    // Sum odd places
    public static int sumOfOddPlace(long number) 
    {
        int sum = 0;
        long n = number;
        while (n > 0) 
        {
            sum += (int)(n % 10); 
            n /= 100;//remove 2 digits
        }
        return sum;
    }

   

    // Return the number of digits in d 
    public static int getSize(long d) {
        if (d == 0) return 1;
        int count = 0;
        while (d != 0) 
        {
            count++;
            d /= 10;
        }
        return count;
    }

    // Return the first k digits from number. if less, return number

    public static long getPrefix(long number, int k) 
    {
        int size = getSize(number);//count number
        if (size <= k) {
            return number;
        }
       
        long div = (long)Math.pow(10, size - k);// divide and keep only first k digits. i GOOGLE 
        return number / div;
    }

   
    public static boolean prefixMatched(long number, int d) 
    {
        return getPrefix(number, getSize(d)) == d;
    }
}