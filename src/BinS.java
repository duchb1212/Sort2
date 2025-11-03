import java.util.*;

public class BinS {
    public static int biS (int[] a,int x) {
        int left = 0 , right = a.length - 1;
        while (left <= right) {
            int mid = (left + (right - left)) / 2;
            if (a[mid] == x) {
                return mid;
            } else if (a[mid] > x) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner a = new Scanner(System.in);
        int n  = a.nextInt();
        int[] arr =  new int[n];
        for (int i = 0 ; i < n ; i++){
            Scanner b = new Scanner(System.in);
            arr[i] = b.nextInt();
        }
        if (biS(arr,n) == -1){
            System.out.println("Khong tim thay");
        } else {
            System.out.println(biS(arr,n));
        }
    }


}