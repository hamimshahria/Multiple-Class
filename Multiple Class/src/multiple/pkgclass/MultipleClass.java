
package multiple.pkgclass;
class PCIU {
    int id;
    String name ;
    public void show() {
    System.out.println("Hi I am a student.");
    }
    public void HELLO(int x) {
    System.out.println("My ID is: "+x);
    }
    public void DISPLAY(int x) {
    System.out.println("I am a student of Port City International University.");
    }
    public void KEEP(int x) {
    System.out.println("Now Iam learning Object Oriented Programing.");
    }
    PCIU(){
    System.out.println("A student ID is created...");
    }
    PCIU(String x){
    System.out.println("A student ID of "+x+" is created.");
    }
}
class MALE{
    int id;
    String name ;
    public void show() {
    System.out.println("Hi, I am a male student.");
    }
    public void HELLO(int x) {
    System.out.println("My Name is Fardil.");
    }
}
class FEMALE{
    int id;
    String name ;
    public void show() {
    System.out.println("Hi, I am a Female student.");
    }
    public void HELLO(int x) {
    System.out.println("My Name is Mahi.");
    }
}
public class MultipleClass {

    public static void main(String[] args) {
    PCIU ob1=new PCIU();
    PCIU ob2=new PCIU("Hamim");
    MALE ob3=new MALE();
    FEMALE ob4=new FEMALE();
    ob1.show();
    ob1.HELLO(100);
    ob2.DISPLAY(100);
    ob2.KEEP(100);
    ob3.show();
    ob3.HELLO(100);
    ob4.show();
    ob4.HELLO(100);
    }
    
}
