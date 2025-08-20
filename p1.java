import java.util.Scanner;

 public class p1{
   static int findMax(int n , int[] arr){
        int max = arr[0];
        for(int i = 0 ; i < n ; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the value of N");
    int n = sc.nextInt();
    int[] nums = new int[n];
    for(int i = 0 ; i < n ; i++){
        nums[i] = sc.nextInt();
    }
    sc.close();
    System.out.println("Entered max number is : " + findMax(n, nums));

}
 
}