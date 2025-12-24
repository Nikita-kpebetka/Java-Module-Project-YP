import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ведите название машины №1");
        String name1;
        while (true) {
            name1 = scanner.next();
            if (!name1.isEmpty())
                System.out.println("Ведите скорость машины №1");
            int speed1 = scanner.nextInt();
            while (speed1 <= 0 || speed1 > 250) {
                System.out.println("Неправильно, попробуй... еще... раз...");
                speed1 = scanner.nextInt();}
            Avto avto1 = new Avto(name1, speed1);


            System.out.println("Ведите название машины №2");
            String name2;
            while (true) {
                name2 = scanner.next();
                if (!name2.isEmpty())
                    System.out.println("Ведите скорость машины №2");
                int speed2 = scanner.nextInt();
                while (speed2 <= 0 || speed2 > 250) {
                    System.out.println("Неправильно, попробуй... еще... раз...");
                    speed2 = scanner.nextInt();}
                Avto avto2 = new Avto(name2, speed2);


                System.out.println("Ведите название машины №3");
                String name3;
                while (true) {
                    name3 = scanner.next();
                    if (!name3.isEmpty())
                        System.out.println("Ведите скорость машины №3");
                    int speed3 = scanner.nextInt();
                    while (speed3 <= 0 || speed3 > 250) {
                        System.out.println("Неправильно, попробуй... еще... раз...");
                        speed3 = scanner.nextInt();}
                    Avto avto3 = new Avto(name3, speed3);

                    Race race = new Race();
                    race.winner(avto1, avto2, avto3);

                }
            }

        }
    }
}
