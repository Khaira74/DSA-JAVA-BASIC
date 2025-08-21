package strings;

// stirngs
//#1
//it has a pool in heap memry
// so when we make 2 stings with same vakue so when we get vakue from string we get it from a single same  variable stored in pool in heap memory

//#2
// when we creat an string object    the value is store in the heap memory outside the pool () 


public class kk {
    public static void main(String[] args) {
        String /* datatype*/a/*ref variabel */="jatt"/*objet  */;
        String b="jatt";
        System.out.println(a==b);// gives true

        String name1=new String("jaat");
        String name2=new String("jaat");
        System.out.println(name1==name2);// false as the values of them are sepratelty stored unlike in withour object creatiino as when we creat obejcts string they are stored indiviadualy outside pool individually

         



        
    }


    
}
