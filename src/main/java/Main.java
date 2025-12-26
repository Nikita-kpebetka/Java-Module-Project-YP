import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите название машины №1");
        String name1 = "";
        int speed1 = 0;
        while (true) {
            name1 = scanner.nextLine().trim();
            if (!name1.isEmpty()) {
                break;}
            System.out.println("Введите что нибудь");}
        while (true) {
            System.out.println("Введите скорость машины №1 ");
            if (scanner.hasNextInt()) {
                speed1 = scanner.nextInt();
                scanner.nextLine();
                if (speed1 > 0 && speed1 <= 250) {
                    break;
                } else {
                    System.out.println("Скорость должна быть от 1 до 250");}
            } else {
                System.out.println("Введите целое число");
                scanner.nextLine();}
        }
        Avto avto1 = new Avto(name1, speed1);


        System.out.println("Введите название машины №2");
        String name2 = "";
        int speed2 = 0;
        while (true) {
            name2 = scanner.nextLine().trim();
            if (!name2.isEmpty()) {
                break;}
            System.out.println("Введите что нибудь");}
        while (true) {
            System.out.println("Введите скорость машины №2 ");
            if (scanner.hasNextInt()) {
                speed2 = scanner.nextInt();
                scanner.nextLine();
                if (speed2 > 0 && speed2 <= 250) {
                    break;
                } else {
                    System.out.println("Скорость должна быть от 1 до 250");}
            } else {
                System.out.println("Введите целое число");
                scanner.nextLine();} }
        Avto avto2 = new Avto(name2, speed2);


        System.out.println("Введите название машины №3");
        String name3 = "";
        int speed3 = 0;

        while (true) {
            name3 = scanner.nextLine().trim();
            if (!name3.isEmpty()) {
                break;}
            System.out.println("Введите что нибудь");}
        while (true) {
            System.out.println("Введите скорость машины");
            if (scanner.hasNextInt()) {
                speed3 = scanner.nextInt();
                scanner.nextLine();
                if (speed3 > 0 && speed3 <= 250) {
                    break;
                } else {
                    System.out.println("Скорость должна быть от 1 до 250");}
            } else {
                System.out.println("Введите целое число");
                scanner.nextLine();} }
        Avto avto3 = new Avto(name3, speed3);


        Race race = new Race();
        race.winner(avto1, avto2, avto3);

        scanner.close();
    }
}
