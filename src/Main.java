
public class Main {

    public static void main(String[] args) {

        EmployeeBook employeeBook = new EmployeeBook();
        employeeBook.creatingEmployee("Крылов И.А.", 1, 160);
        employeeBook.creatingEmployee("Ломоносов М.В.", 2, 310);
        employeeBook.creatingEmployee("Некрасов Н.А.", 3, 290);
        employeeBook.creatingEmployee("Пушкин А.С.", 3, 180);
        employeeBook.creatingEmployee("Тютчев Ф.И.", 1, 244);
        employeeBook.creatingEmployee("Цветаева М.C.", 5, 330);
        employeeBook.creatingEmployee("Пастернак Б.Л.", 1, 170);
        employeeBook.creatingEmployee("Чуковский К.И.", 1, 280);
        employeeBook.creatingEmployee("Берестов В.Д.", 2, 330);
        employeeBook.creatingEmployee("Барто А.Л.", 5, 300);
        employeeBook.creatingEmployee("Гогль Н.В.", 4, 200);


        System.out.println("Метод: addEmployeeToList");
        employeeBook.addEmployeeToList();

        System.out.println("Расчет средней зарплаты");
        employeeBook.averageSalaryCalculator();

        System.out.println("Метод:calculatorTaxes");
        employeeBook.calculatorTaxes("PROPORTIONAL");
        employeeBook.calculatorTaxes("PROGRESSIVE");

        System.out.println("Метод: salaryIndex1");
        employeeBook.salaryIndex1(1, 4);

        System.out.println("Метод: firstEmployeeWithHighSalary");
        employeeBook.firstEmployeeWithHighSalary(200, 5);

        System.out.println("Метод: employeeWithSalaryWage");
        employeeBook.employeeWithSalaryWage(300, 3);


    }
}