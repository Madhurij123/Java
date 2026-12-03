interface A{
    void show(); /* abstract/public */
}
interface B{
    void display();
}
public class Interface1 implements A,B {

    @Override
    public void display() {
        // TODO Auto-generated method stub
        System.out.println("Interface A");
    }

    @Override
    public void show() {
        // TODO Auto-generated method stub
        System.out.println("Interface B");
    }
    
public static void main(String args[])
{
     Interface1 a = new Interface1();
     a.display();
     a.show();
}
    
}
