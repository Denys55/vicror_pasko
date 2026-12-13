public class Task6 {
    public static void main(String[] args) {
        int billKopecks = 125050;
        int friends = 3;

        int shareKopecks = billKopecks / friends;
        int remainderKopecks = billKopecks % friends;

        System.out.println("Счет: " + (billKopecks / 100) + " грн " + (billKopecks % 100) + " коп");
        System.out.println("Друзей: " + friends);
        System.out.println("Каждый платит: " + (shareKopecks / 100) + " грн " + (shareKopecks % 100) + " коп");
        System.out.println("Остаток (доплатит один): " + remainderKopecks + " коп");
    }
}
