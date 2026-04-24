import java.util.concurrent.atomic.AtomicInteger;


public class Employee {
    private String name;
    private int department;
    private int salary;
    private int id;
    private static int counter = 0;

    public Employee(String name, int department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = counter++;
    }

    //Getter's
    public String getName() {
        return this.name;
    }

    public int getDepartment() {
        return this.department;
    }

    public int getSalary() {
        return this.salary;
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
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        id++;
        return "Id: " + id + " Ф.И.О.: " + name + " Отдел: " + department + " Зарплата: " + salary;
    }

    public void printShortInfo() {
        System.out.println(name + salary);
    }

}
