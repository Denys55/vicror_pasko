public class Task4 {
    public static void main(String[] args) {
        // Покупка в канцелярском магазине
        String shop = "Канцтовары";
        int notebooks = 3;
        int notebookPrice = 25;
        double penPrice = 12.5;
        char penColor = 'К';

        double totalPrice = notebooks * notebookPrice + penPrice;
        double halfNotebooks = notebooks * notebookPrice / 2.0;   // тетради пополам с другом

        System.out.println("Магазин: " + shop);
        System.out.println("Тетради: " + (notebooks * notebookPrice) + " грн");
        System.out.println("Ручка (" + penColor + "): " + penPrice + " грн");
        System.out.println("Итого: " + totalPrice + " грн");
        System.out.println("Сдача со 100 грн: " + (100 - totalPrice) + " грн");
        System.out.println("С каждого за тетради: " + halfNotebooks + " грн");
    }
}
