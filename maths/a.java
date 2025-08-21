package maths;

public class a {
    public static void main(String[] args) {
        
    }
    // count
    static int counts(int a){
        int count=0;
        while(a>0){
            count=count+1;
            a=a/10;

            

        }
        return count;
    }
    // print al divisors
    static void divisors(int a){
        for(int i=1;i<=a;i++){

            if(a%i==0){
                
                System.out.println(i);

            }
        }
    }
    /// prime umbers
    static boolean prime(int a){
        if(a==1){
            return false;
        }
        for(int i=2;i<a;i++){

            if(a%i==0){
                
               return false;

            }
        }
        return true;

    }




    // kunal kushwaha  https://youtu.be/lmSpZ0bjCyQ?si=KGyw6qyX3u6upIL9
    // 4/01/2025


    // seives erathonses
    // count the prime numbers till n using best time and spcae complexity 


    public int countPrimes(int n) {



        boolean []prime=new boolean[n+1];
        int ans= seive(n,prime);
        return ans;
    }
    int seive(int n,boolean[]prime){

        int count=0;



        if(n<=1){
            return 0;
        }
        for(int i=2;i*i<=n;i++){
            if(!prime[i]){
                for(int j=i*i;j<=n;j+=i){// as the numbers like are not prime so false 
                    prime[j]=true;
                }
            }
        }
        for(int i=2;i<n;i++){
            if(!prime[i]){
                count++;


            }
        }
        return count;


    }

    public static int[] lcmAndGcd(int a, int b) {
        int gcd=Gcd(a,b);
        int lcm=(a*b)/gcd;
        int []arr=new int[2];
        arr[0]=lcm;
        arr[1]=gcd;
        return arr;
        
        
        
        // code here
    }
    public static int Gcd(int a, int b) {
        
        if(b==0){
            return a;
        }
        return Gcd(b,a%b);
    }

    







    
}
