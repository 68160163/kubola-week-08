import java.util.Scanner;

public class Main6_1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Main6[] st = new Main6[10];


        for (int i = 0; i < 10; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            st[i] = new Main6();
            st[i].input(sc);
            st[i].calculateTotal();
            st[i].calculateGrade();
        }


        System.out.println("\n========== Student Report ==========");
        System.out.println("ID\tName\tTotal\tGrade");

        for (int i = 0; i < 10; i++) {
            st[i].display();
        }
    }
}
