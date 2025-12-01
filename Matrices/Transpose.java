import java.util.*;
public class Transpose {
  static int[][] transpose(int[][] a,int r,int c){
    int[][] res=new int[c][r];
    for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
        res[j][i]=a[i][j];
      }
    }
    return res;
  }
  static void transposeInplace(int[][] a,int r,int c){
    for(int i=0;i<r;i++){
      for(int j=i+1;j<c;j++){
        int temp=a[i][j];
        a[i][j]=a[j][i];
        a[j][i]=temp;
      }
    }
  }
  static void printArray(int[][] a){
    for(int i=0;i<a.length;i++){
      for(int j=0;j<a[i].length;j++){
        System.out.print(a[i][j]+" ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    Scanner s=new Scanner(System.in);
    System.out.print("Enter no of rows:");
    int r=s.nextInt();
    System.out.print("Enter no of cols:");
    int c=s.nextInt();
    int[][] a=new int[r][c];
    System.out.println("Enter the values:");
    for(int i=0;i<r;i++){
      for(int j=0;j<c;j++){
        a[i][j]=s.nextInt();
      }
    }
    // int[][] ans=transpose(a, r, c);
    // System.out.println("Transpose:");
    // printArray(ans);

    transposeInplace(a,r,c);
    printArray(a);
  }
}
