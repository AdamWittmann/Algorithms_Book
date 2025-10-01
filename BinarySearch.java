

public class BinarySearch {
    int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};

    public static int bs(int[] A, int target){
        int e = A.length - 1;
        int s = 0;
        while(s <= e){
            int mid = s+(e-s)/2;
            if(A[mid]==target){
                return mid;
            }
            else if(A[mid] < target){
                s = mid+1;
            }
            else{
                e = mid -1;
            }
            
        }
        return -1;
    }
    public static int recbs(int[] B, int target, int start, int end){
        if(start > end) return -1;
        int mid = start + (end-start)/2;
        if(B[mid]==target)
            return mid;
        else if(B[mid] > target){
            return recbs(B, target,start,mid-1 );
        }
        else{
            return recbs(B,target,mid+1,end);
        }
    }

    public static void main(String[] args) {
        BinarySearch binarySearch = new BinarySearch();
        int ans = recbs(binarySearch.arr, 25, 0 ,binarySearch.arr.length);
        System.out.println("Result: " + ans);
    }
}
