//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";


        String fullName = lastName + " " + firstName + " " + middleName;

        System.out.println("Ф. И. О. сотрудника — " + fullName);

        System.out.println("Задача2");

        String upperCaseFullName = fullName.toUpperCase();

        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + upperCaseFullName);

        System.out.println("Задача3");

        String fullName2= "Иванов Семён Семёнович";
        String correctedFullName = fullName2.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + correctedFullName);

        }
    }
