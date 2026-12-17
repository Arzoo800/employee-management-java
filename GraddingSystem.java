import java.util.Scanner;

public class GradingSystem {

    public double calcAvg(int quiz1, int quiz2) {
        return (quiz1 + quiz2) / 2.0;
    }

    public double calcAvg(int project1, double project2) {
        return (project1 + project2) / 2.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Quiz Grade ---");
        System.out.print("Enter marks for quiz 1: ");
        int quiz1 = sc.nextInt();

        System.out.print("Enter marks for quiz 2: ");
        int quiz2 = sc.nextInt();

        System.out.println("--- Project Grade ---");
        System.out.print("Enter marks for project 1: ");
        int project1 = sc.nextInt();

        System.out.print("Enter marks for project 2: ");
        double project2 = sc.nextDouble();

        GradingSystem grading = new GradingSystem();

        double quizAvg = grading.calcAvg(quiz1, quiz2);
        double projectAvg = grading.calcAvg(project1, project2);

        System.out.println("Average Quiz grade: " + quizAvg);
        System.out.println("Average project grade: " + projectAvg);

            }
}