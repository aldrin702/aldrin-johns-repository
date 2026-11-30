import java.util.Scanner;

public class Matrix {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);

//Declare the number of rows and columns
int row = 3;
int column = 3;

// Allow declaration of elements from 1-9
int[][] MatrixArray = new int[row] [column];
System.out.println("Enter the elements of the array:");
for (int i = 0; i < row; i++) {
for (int j = 0; j < column; j++) {
    MatrixArray[i][j] = scanner.nextInt();
}
}

System.out.print("\n");

//Display the Arrays
System.out.println("Here are the items... Row Sum\t\tColumn Sum");
int rsum = 0, csum=0;
int diagSum = 0, diagSum2 = 0;

for (int i = 0; i < MatrixArray.length; i++)
{
for (int j = 0; j < MatrixArray[i].length; j++) 
{  
System.out.printf("%5d", MatrixArray[i][j]);
rsum = rsum + MatrixArray[i][j];
csum = csum + MatrixArray[j][i];
}
System.out.printf("%15d%15d", rsum, csum);
System.out.println("\n");
System.out.println("\n");
diagSum = diagSum + MatrixArray[i][i];
diagSum2 += MatrixArray[i][MatrixArray.length - 1 - i];
}



System.out.println("\n\nDiagonal Sum 1 :" + diagSum);
System.out.println("Diagonal Sum 2 :" + diagSum2);

    scanner.close();

}
}

