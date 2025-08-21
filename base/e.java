package base;
import java.util.Scanner;

public class e {
    public static void main(String[] args){



        sum();// callling function 



        int answer=sumo();// calling function
        System.out.println(" ok herer it is returnign values"+answer);


        String lkjhgfdsa=okji();// cAlling return type function 
        System.out.println(" ok herer it is returnign values"+lkjhgfdsa);





    }

    // not returning
    static void sum(){// void becoase it is not returning anthitng
        Scanner input=new Scanner(System.in);
        System.out.println("eneter the numbr 1");

        int num1=input.nextInt();
        System.out.println("eneter the numbr 2");

        int num2=input.nextInt();
        int sum=num1+num2;
        System.out.println("the sum is"+sum);
    }





    // returing interger


    static int sumo(){// void becoase it is not returning anthitng
        Scanner input=new Scanner(System.in);
        System.out.println("eneter the numbr 1");

        int num1=input.nextInt();
        System.out.println("eneter the numbr 2");

        int num2=input.nextInt();
        int sum=num1+num2;
        return sum;
    }


    // string
    static String okji(){// void becoase it is not returning anthitng
        String hloiv="jasdfguytresdfghjkn jhgfdfghgfc mjhgfhbv";
        return hloiv;
        
    }
    
    
}
