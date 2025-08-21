package base;

// full  runnig exapMLE OF code
import java.util.Scanner;
public class d {
    public static void main(String[] args){



    // Scanner input =new Scanner(System.in);// taking input
    // System.out.println("neter some input");// priyitgn helpinmg text
    
    // Scanner jlo=new Scanner (System.in);
    // System.out.println(jlo.next().trim() /*to remove spaces biefroe inout  */ );
    
    
    // //eg1
    // int answer=input.nextInt();// storiung value if input in a  variable 
    // System.out.println("the solutin is"+answer);// printing final solution 


    // // eg 2
    // float marks=input.nextFloat();
    // System.out.println(marks);// returns answer in float while taking input in integer 




    // // type casting
    // int num=(int)(67.68f);
    // System.out.println(num);




    // int a=257;
    // byte b=(byte)(a);
    // System.out.println(b);

    // int number="A";
    // System.out.println(number);// it gives ASCCI value    A-65  a=97




    // // if loop
    // int a=10;
    // if(a==10){
    //     System.out.println("hlo okokok");
    // }
    // // while loop
    // int count=1;
    // while(count !=5){
    //     System.out.println("loop is running");
    //     count++;
    // }

    // // do while
    // // it runs atleast once evenv if condition not applys
    // int hile=1;
    //  do{
    //     System.out.println("ok i got it ");

    //  }while(hile!=1);

    // // for loop
    // for(int ops=0;ops<5;ops++){
    //     System.out.println(count);
    
    // }
    // fibonachi
    Scanner answr=new Scanner(System.in);
    System.out.println("enter the number:");
    int answrs=answr.nextInt();
    int first=0;
    int second=1;
    int cnt=2;
    while(cnt<=answrs){
        int temp=second;
        second=first+second;
        first=temp;
        cnt++;

    }
    System.out.println(second);




    //counting occurences
    // 123454645
    Scanner hloo=new Scanner(System.in);
    int countno=hloo.nextInt();

    Scanner ohlo=new Scanner(System.in);
    int key=ohlo.nextInt();
    int count=0;

    while(countno>0){
        int digit;
        digit=countno%10;
        if(digit==key){
            count++;
        }
        countno=countno/10;

    }
    System.out.println(count);












    }


    

    
}


 