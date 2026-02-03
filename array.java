import java.util.Arrays;

public class array {
    public static void main(String[] args) {
        int[] arr = {9,6,7,6,3};
        int target = 60;
        System.out.println(Arrays.toString(twosum(arr,target)));
    }
    static int[] twosum(int [] arr,int target){
        for(int i =0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    return new int[]  {i,j};
                }
            }
        }
        return new int[]  {-1,-1} ;
    }
}
