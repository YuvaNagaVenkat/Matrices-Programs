import java.util.*;
public class ReverseRow {
  static void printArray(int[][] a){
    for(int i=0;i<a.length;i++){
      for(int j=0;j<a[i].length;j++){
        System.out.print(a[i][j]+" ");
      }
      System.out.println();
    }
  }
  static void Reverse(int[][] a){
    int r=a.length;
    for(int i=0;i<r;i++){
      int left=0;
      int right=a[i].length-1;
      while(left<right){
        int temp=a[i][left];
        a[i][left]=a[i][right];
        a[i][right]=temp;
        left++;
        right--;
      }
    }
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.print("Enter no of rows:");
    int r=s.nextInt();
    System.out.print("Enter no of cols:");
    int c=s.nextInt();
    int[][] a=new int[r][c];
    System.out.println("Enter no of values:");
    for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
        a[i][j]=s.nextInt();
      }
    }
    Reverse(a);
    System.out.println("Reverse:");
    printArray(a);
  }
}
