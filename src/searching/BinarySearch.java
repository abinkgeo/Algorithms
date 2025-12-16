package searching;

public class BinarySearch {

    public static <T extends Comparable <T>> int binarySearch(T[] arr,T key){
        int low=0;
        int high=arr.length-1;

        while(low<=high){
            int mid=low+(high-low)/2;
            int compare=arr[mid].compareTo(key);
            if(compare==0){
                return mid;
            }
            else if(compare>0){
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }

        return -1;
    }
}
