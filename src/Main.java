import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Employee person1 = new Employee("Иванов Иван Иваночич", 1, 320);
        Employee person2 = new Employee("Петров Петр Петрович", 2, 290);
        Employee person3 = new Employee("Иванова Галина Ивановна", 2, 330);
        Employee person4 = new Employee("Жуковский Василий Андреевич", 4, 540);
        Employee person5 = new Employee("Тютчев Фёдор Иванович", 3, 480);
        Employee person6 = new Employee("Фет Афанасий Афанасьевич", 4, 345);
        Employee person7 = new Employee("Бунина Анна Петровна ", 1, 243);
        Employee person8 = null;

        System.out.println(person1);
        EmployeeBook.addEmployeeToList(person2);


    }
}