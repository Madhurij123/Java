class Program{
    static double intrestRate = 5.0;
    double balance;

    Program(double balance){
        this.balance = balance;
    }

    static void setIntrestRate(double rate){
        intrestRate = rate;
    }

    void calculate(){
        double intrest = balance * intrestRate /100/12;
        System.out.println(intrest);
    }

}

public class StaticVariable {
    public static void main(String[] args){
        Program a = new Program(12);
        a.calculate();

        Program.setIntrestRate(6.0);

        a.calculate();
    }
    
}
