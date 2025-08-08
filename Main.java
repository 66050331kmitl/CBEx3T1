import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ScoreSource source = new ScoreSource();

        Display sub1 = new Display("Subscriber1");
        Display sub2 = new Display("Subscriber2");

        source.addListener(sub1);
        source.addListener(sub2);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter Score: ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                break;
            }
            source.setScore(input);
        }
        scanner.close();
    }
}
