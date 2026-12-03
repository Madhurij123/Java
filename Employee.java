class Program{
    int id;
    double salary;

    Program(int id,double salary){
        this.id = id;
        this.salary = salary;
    }

    void setSalary(double salary){
        this.salary=salary;
    }

    double getSalary(){
        return salary;
    }

    void increaseSalary(){
        salary = salary + (salary * 10 / 100);
    }

    void display()
    {
        System.out.println("Salary:"+salary);
    }

    
}

public class Employee {
    public static void main(String[] args)
    {
        Program p = new Program(101,1000.0);
        p.display();

        p.increaseSalary();

        p.display();
    }
}
