package searching;


import static searching.LinearSearch.linearSearch;

public class Main {
    public static void main(String[] args) {

        String arr1[]={"Java","Python","C"};
        Integer[] arr2 ={4,5,1,3,2,7,6};

        System.out.println(linearSearch(arr1,"C"));
        System.out.println(linearSearch(arr2,7));




    }
}