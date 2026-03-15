import java.util.Scanner;

public class GradeSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter total number of subjects: ");
        int count = input.nextInt();

        int sumMarks = 0;

        for(int i = 1; i <= count; i++) {
            System.out.print("Enter marks of subject " + i + ": ");
            int score = input.nextInt();
            sumMarks = sumMarks + score;
        }

        double avg = (double) sumMarks / count;

        char resultGrade;

        if(avg >= 90)
            resultGrade = 'A';
        else if(avg >= 75)
            resultGrade = 'B';
        else if(avg >= 60)
            resultGrade = 'C';
        else if(avg >= 50)
            resultGrade = 'D';
        else
            resultGrade = 'F';

        System.out.println("\n----- Student Result -----");
        System.out.println("Total Marks Obtained: " + sumMarks);
        System.out.println("Average Percentage: " + avg + "%");
        System.out.println("Grade Achieved: " + resultGrade);

        input.close();
    }
}
