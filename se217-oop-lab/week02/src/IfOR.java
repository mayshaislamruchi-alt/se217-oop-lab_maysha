public class IfOR {
    public static void main(String[] args) {
        String day = "Saturday";
        if (day.equals("Friday") || day.equals("Saturday")) {
            System.out.println("Weekend!");
        } else {
            System.out.println("Weekday");
        }
    }
}