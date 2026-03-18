public class Main {
    public static void main(String[] args) {
        int balance = 250;
        int payment = 1400;

        int bonus;
        if (payment > 1000) {
            bonus = payment / 100;
        } else {
            bonus = 0;
        }

        int totalAccount = balance + payment + bonus;

        System.out.println("Бонус: " + bonus + " руб.");
        System.out.println("Итоговый счет: " + totalAccount + " руб.");
            }
}