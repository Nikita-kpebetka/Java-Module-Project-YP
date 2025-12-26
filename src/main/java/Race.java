public class Race {
    String liderName = " ";
    int distance = 0;


    public void winner(Avto car1, Avto car2, Avto car3) {

        Avto winner = car1;
        if (car2.getSpeed() > winner.getSpeed()) {
            winner = car2;}

        if (car3.getSpeed() > winner.getSpeed()) {
            winner = car3;}

        this.liderName = winner.getName().toString();
        System.out.println("Самая быстрая машина \n" + liderName);}
}
