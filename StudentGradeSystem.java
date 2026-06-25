import java.util.Scanner;
public class StudentGradeSystem {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        int[] marks = new int[5];
        String[] subjects = {"Maths","Science","English","Hindi","Social"};
        System.out.println("Enter marks out of 100: ");
        for(int i = 0;i<5;i++){
            System.out.print(subjects[i] + ": ");
        marks[i] = sc.nextInt();
        }
        int total = 0;
        for (int m : marks){
            total += m;
        }
        double average = total/5.0;
        String grade;
        if(average>=90) grade = "A+";
        else if(average>=80) grade = "A";
        else if (average>=70) grade = "B";
        else if (average>=60) grade = "C";
        else if (average>=50) grade = "D";
        else                  grade = "F";

        System.out.println("\n====================================");
        System.out.println("                Result Card             ");
        System.out.println("======================================");
        System.out.println("Name     : " + name);
        System.out.println("---------------------------------------");
            for(int i = 0;i<5;i++);
            {int i = 0;
                System.out.println(subjects[i] + "\t: "  + marks[i]);
            }
            System.out.println("----------------------------------");
        System.out.println("Total : " + total + "/500");
        System.out.println("Average : " + String.format("%.2f", average ));
        System.out.println("Grade : " + grade);
        System.out.println("======================================");
        sc.close();
    }
}