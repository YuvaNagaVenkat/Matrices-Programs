import java.util.*;
public class Multiplication {
  static void printArray(int[][] arr){
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[i].length;j++){
        System.out.print(arr[i][j]+" ");
      }
      System.out.println();
    }
  }
  static void mul(int[][] a,int r1,int c1,int[][] b,int r2,int c2){
    if(c1!=r2){
      System.out.print("Matrix multiplication is not possible");
      return;
    }
    int[][] c=new int[r1][c2];
    for(int i=0;i<r1;i++){
      for(int j=0;j<c2;j++){
        int sum=0;
        for(int k=0;k<c1;k++){
          sum+=a[i][k]*b[k][j];
        }
        c[i][j]=sum;
      }
    }
    System.out.println("Multiplication:");
    printArray(c);
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.print("Enter the number of rows of matx-1:");
    int r1=s.nextInt();
    System.out.print("Enter the number of cols of matx-1:");
    int c1=s.nextInt();
    int[][] a=new int[r1][c1];
    System.out.println("Enter the values of matx-1:");
    for(int i=0;i<r1;i++){
      for(int j=0;j<c1;j++){
        a[i][j]=s.nextInt();
      }
    }

    System.out.print("Enter the number of rows of matx-2:");
    int r2=s.nextInt();
    System.out.print("Enter the number of cols of matx-2:");
    int c2=s.nextInt();
    int[][] b=new int[r2][c2];
    System.out.println("Enter the values of matx-2:");
    for(int i=0;i<r2;i++){
      for(int j=0;j<c2;j++){
        b[i][j]=s.nextInt();
      }
    }
    mul(a, r1, c1, b, r2, c2);
  }
}
