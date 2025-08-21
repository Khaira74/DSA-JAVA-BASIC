package OOPS.abstaction;

import questions.peakInMountain;

public class Main {
    public static void main(String[] args) {
        Son son=new Son();
        son.career();
        Daughter daughter=new Daughter();
        daughter.career();


        // 2
        // we cannot make objects of abstract class
        // parent mom=new parent();// gves error

        
    }
    
}
