package strings;

import java.util.Random;

// string buffer-- just like string builder
// it has capacity for continous storage of the string 
public class buffer {
    public static void main(String[] args) {



        // initializing buffer
        //1
        StringBuffer sb=new StringBuffer();
        System.out.println(sb.capacity());// it gives the buufer sizeee  //16 by deault


        //2
        StringBuffer sb1=new StringBuffer(30);
        System.out.println(sb1.capacity());// it gives the buufer sizeee


        //3
        StringBuffer sb2=new StringBuffer("okookadsf");



        
        
        sb.append("jattlife");

        sb.insert(1, "LLLL");
        System.out.println(sb);


        sb.replace(0, 3,"reaplced");

        sb.delete(0, 3);
        System.out.println(sb);
        String str=sb.toString();
        System.out.println(str);


        
    }
    // creating random int of size n

    static String randoming(int n){
        StringBuffer sb=new StringBuffer();
        Random random= new Random();
        for(int i=0;i<n;i++){
            int randomchar=97+(int)(random.nextFloat()*26);
            sb.append((char)randomchar);


        }
        return sb.toString() ;

    }
    
}
