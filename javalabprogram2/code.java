class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("------------------");
    }
}

public class EmployeeDemo {
    static void main() {
        Employee e1=new Employee(1,"sai",30000);
        Employee e2=new Employee(2,"Ravi",40000);
        Employee e3=new Employee(3,"Kiran",50000);

        e1.display();
        e2.display();
        e3.display();
    }
}
