public class IfElseAND2 {
    public static void main(String[] args) {
        int age = 21;
        boolean hasId = true;
        if (age >= 18 && hasId) {
            System.out.println("Eligible for entry");
        } else {
            System.out.println("Not eligible");
        }
    }
}