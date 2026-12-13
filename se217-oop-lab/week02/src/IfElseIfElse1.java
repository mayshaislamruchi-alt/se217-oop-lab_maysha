public class IfElseIfElse1 {
    public static void main(String[] args) {
        int score = 75;
        if (score >= 80) {
            System.out.println("A+");
        } else if (score >= 70) {
            System.out.println("A");
        } else if (score >= 60) {
            System.out.println("A-");
        } else {
            System.out.println("Needs improvement");
        }
    }
}