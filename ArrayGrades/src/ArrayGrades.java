import java.util.Scanner;
public class ArrayGrades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      //Allow grade input
      int[][][] grades = new int[2][3][3];
      String[] subjects = {"Java", "Database", "Networking"};

      for (int i = 0; i < 2; i++) {
        System.out.println("\nSection: " + (i + 1));

      for (int j = 0; j < 3; j++) {
        System.out.println("\nStudent " + (j + 1));

      for (int k = 0; k < 3; k++) {
         System.out.print(subjects[k] + ": ");
         grades[i][j][k] = sc.nextInt();
       }
    }
}
    

    //Calculation of averages and displaying grades
    System.out.println("\n\nIT DEPARTMENT GRADING SYSTEM");

     for (int i = 0; i < 2; i++) {
     System.out.println("\nSection " + (i + 1));
     System.out.println("------------------------");
 
     int sectionTotal = 0;

     for (int j = 0; j < 3; j++) {
      System.out.println("\nStudent " + (j + 1));

     int studentTotal = 0;

     for (int k = 0; k < 3; k++) {
     System.out.println(subjects[k] + ": " + grades[i][j][k]);

     studentTotal += grades[i][j][k];
     sectionTotal += grades[i][j][k];
    }

     double studentAverage = studentTotal / 3.0;
    System.out.printf("Student Average: %.2f%n", studentAverage);
    }

    double sectionAverage = sectionTotal / 9.0;
    System.out.printf("Section Average: %.2f%n", sectionAverage);
    }

    sc.close();



    }
}

