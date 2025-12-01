import java.util.*;
public class Intialization{
  static void printArray(int[][] arr){
    for(int i=0;i<arr.length;i++){
      for(int j=0;j<arr[i].length;j++){
        System.out.print(arr[i][j]+" ");
      }
      System.out.println();
    }
  }
  public static void main(String[] args) {
    int[][] arr2={{1,2,3},//Jagged Array
                  {3,4,5},
                  {6,7}
                 };
    // Scanner s=new Scanner(System.in);
    // System.out.print("Enter no of rows:");
    // int r=s.nextInt();
    // System.out.print("Enter no of col:");
    // int c=s.nextInt();
    // int[][] arr1=new int[r][c];
    
    // System.out.println("Enter arr ele");
    // for(int i=0;i<arr1.length;i++){
    //   for(int j=0;j<arr1[i].length;j++){
    //     arr1[i][j]=s.nextInt();
    //   }
    // }
    printArray(arr2);
  }
}