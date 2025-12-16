package searching;


import static java.util.Arrays.binarySearch;
import static searching.LinearSearch.linearSearch;

public class Main {
    public static void main(String[] args) {

    Integer arr[]={1,2,3,4,5,6,7,8,9};
    String str[]={"F","G","H","I","J","K","L","M"};
     System.out.println(binarySearch(arr,8));
     System.out.println(binarySearch(str,"J"));




    }
}