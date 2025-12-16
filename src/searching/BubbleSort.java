package searching;

public class BubbleSort {

    public static <T extends  Comparable<T>> void bubbleSort(T arr[]){

        for(int i=0;i<arr.length;i++){
            for(int j=0;j< arr.length-i-1;j++){

                if (arr[j].compareTo(arr[j+1])>0){
                    T temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }

    }


    public static void main(String[] args) {

        Integer arr[]={5,3,2,1,4};

        bubbleSort(arr);
        for(int a:arr){
            System.out.print(a+" ");
        }
    }



}
