package searching;

public class SelectionSort {

    public static <T extends Comparable<T>> void selectionSort(T[] arr) {

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                if (arr[j].compareTo(arr[minIndex]) < 0) {
                    minIndex = j;
                }
            }

            T temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }


    public static void main(String[] args) {

        Integer arr[]={9,1,0,2,8,3,4,7,5,6};

        selectionSort(arr);

        for(int n:arr){
            System.out.print(n+" ");
        }
    }
}
