public class EmployeeBook {

    private final Employee[] book = new Employee[10];


    public void addEmployeeToList() {
        for (Employee employee : book) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    //Расчет средней зарплаты
    public int averageSalaryCalculator() {
        int sum = 0;
        int counter = 0;
        for (Employee element : book) {
            if (element != null) {
                sum = sum + element.getSalary();
                counter++;
            }
        }
        return sum / counter;
    }

    // Расчет налогов
    public void calculatorTaxes(String taxationSystem) {
        System.out.println("Расчет налога по системе: " + taxationSystem);
        for (Employee employee : book) {
            if (employee != null) {
                double tax = calculateTax(employee, taxationSystem);
                System.out.println("Сотрудник: " + employee.getName() + ", Зарплата: " + employee.getSalary() + ", Налог: " + tax);
            }
        }
    }

    public double calculateTax(Employee employee, String taxationSystem) {
        switch (taxationSystem.toUpperCase()) {
            case "PROPORTIONAL":
                return employee.getSalary() * 0.13;
            case "PROGRESSIVE":
                int salary = employee.getSalary();
                if (salary < 150) {
                    return salary * 0.13;
                } else if (salary < 350) {
                    return salary * 0.17;
                } else if (salary > 350) {
                    return salary * 0.21;
                }

            default:
                System.out.println("Неизвестная система налогооблажения");
                return 0.0;
        }
    }



    public void salaryIndex1(int department, int percent) {
        for (Employee employee : book) {
            if (employee != null && employee.getDepartment() == department) {
                int currentSalary = employee.getSalary();
                employee.setSalary((int) (currentSalary * (percent / 100f + 1)));
            }
        }
    }


    public void firstEmployeeWithHighSalary(int minSalary, int department) {
        for (int i = 0; i < book.length; i++) {
            Employee employee = book[i];
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > minSalary) {
                System.out.printf("Сотрудник (%d): ", i);
                employee.printShortInfo();
                break;
            }
        }
    }


    public void employeeWithSalaryWage(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;
        while (index < book.length && count < employeeNumber) {
            Employee employee = book[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            index++;

            if (count == employeeNumber) {
                break;
            }
        }

        if (count == 0) {
            System.out.println("Сотрудников с тамкими параметрами не найдено");
        }
    }


    public boolean searchEmployees(Employee targetEmployee) {
        for (Employee employee : book) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }

    public boolean creatingEmployee(String name, int department, int salary) {
        int index = freeIndex();
        if (index == -1) {
            System.out.println("Хранилище заполнено");
            return false;
        }
        book[index] = new Employee(name, department, salary);
        return true;

    }

    private int freeIndex() {
        for (int i = 0; i < book.length; i++) {
            if (book[i] == null) {
                return i;
            }
        }
        return -1;
    }

    //нет
    public Employee searchEmployeeById(int id) {
        for (Employee employee : book) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}
