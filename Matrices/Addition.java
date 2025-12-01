import java.util.*;
public class Addition {
  static void printArray(int[][] arr){
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[i].length;j++){
        System.out.print(arr[i][j]+" ");
      }
      System.out.println();
    }
  }
  static void add(int[][] a,int r1,int c1,int[][] b,int r2,int c2){
    if(r1!=r2||c1!=c2){
      System.out.print("Matrix addition is not possible");
      return;
    }
    int[][] sum=new int[r1][c1];
    for(int i=0;i<r1;i++){
      for(int j=0;j<c2;j++){
        sum[i][j]=a[i][j]+b[i][j];
      }
    }
    printArray(sum);
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.print("Enter the rows of matx 1:");
    int r1=s.nextInt();
    System.out.print("Enter the colums of matx 1:");
    int c1=s.nextInt();
    int[][] a=new int[r1][c1];
    System.out.println("Enter values of matrix1:");
    for(int i=0;i<r1;i++){
      for(int j=0;j<c1;j++){
        a[i][j]=s.nextInt();
      }
    }
    System.out.print("Enter the rows of matx 2:");
    int r2=s.nextInt();
    System.out.print("Enter the colums of matx 2:");
    int c2=s.nextInt();
    System.out.println("Enter the values of matrix2:");
    int[][] b=new int[r2][c2];
    for(int i=0;i<r2;i++){
      for(int j=0;j<c2;j++){
        b[i][j]=s.nextInt();
      }
    }
    add(a, r1, c1, b, r2, c2);
  }
}
