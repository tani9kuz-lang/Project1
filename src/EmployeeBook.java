import java.util.Arrays;

public class EmployeeBook {
    static private Employee[] book = new Employee[10];

    public static void addEmployeeToList(Employee newEmployee) {
        if (newEmployee == null);
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                book[i] = newEmployee;
                System.out.println(Arrays.toString(book));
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