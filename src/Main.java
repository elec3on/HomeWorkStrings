public class Main {
    public static void main(String[] args) {
// Задача № 1
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        // Собираем Ф. И. О. в формате «Фамилия Имя Отчество»
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Задача № 1");
        System.out.println("Ф. И. О. сотрудника - " + fullName);
        System.out.printf("-------------------------------------------------------%n%n");
// Задача № 2
        System.out.println("Задача № 2");
        // Преобразуем символы в верхний регистр
        System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета - " + fullName.toUpperCase());
        System.out.printf("-------------------------------------------------------%n%n");
// Задача № 3
        fullName = "Иванов Семён Семёнович";
        System.out.println("Задача № 3");
        fullName = fullName.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника - " + fullName);
        System.out.printf("-------------------------------------------------------%n");
    }
}