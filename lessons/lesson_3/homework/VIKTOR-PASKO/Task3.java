public class Task3 {
    public static void main(String[] args) {
    int totalSeconds = 3661;
    int hours = totalSeconds / 3600;
    int minutes = (totalSeconds % 3600) / 60;
    int seconds = totalSeconds % 60;
    System.out.println(totalSeconds+" сек = " + hours + " ч " + minutes + " мин " + seconds + " сек");
}
}
