import java.util.Arrays;

public class EmployeeBook {
    static Employee[] book = new Employee[10];

    public boolean addEmployeeToList(Employee newEmployee) {
        if (newEmployee == null) return false;
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null);{
                book[i] = newEmployee;
                break;
            }
        }
    }

    public static void listAllEmployees() {
        for (Employee e : book) {
            if (e != null) {
                System.out.println(e);
            }

        }
    }
}