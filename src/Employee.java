import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;


public class Employee {
    private String name;
    private int department;
    private int salary;
    private final int id;
    private static int counter = 0;

    public Employee(String name, int department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = counter++;
    }

    //Getter's
    public String getName() {
        return name;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }


    // Setter's
    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Employee employee = (Employee) o;
        return Objects.equals(salary, employee.salary);
    }

    @Override
    public String toString() {
        return "Id: " + this.id + " Ф.И.О.: " + this.name + " Отдел: " + this.department + " Зарплата: " + this.salary;
    }

    public void printShortInfo() {
        System.out.println(name + salary);
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(salary);
    }

}
