package ordenamiento;

import java.util.Arrays;

public class SelectionSort {
    public static <T extends Comparable<T>> void selectionSort(T[] array){
        int totalIter = 0;
        for(int i = 0; i < array.length; i++){
            int min = i;
            for(int j = i+1; j < array.length; j++){
                if(array[j].compareTo(array[min]) < 0){
                    min = j;
                }
                totalIter++;
            }
            if(min != i){
                T aux = array[i];
                array[i] = array[min];
                array[min] = aux;
            }
        }
        System.out.println("Total Iteraciones: " + totalIter);
    }
    public static void main(String[] args) {
        Integer[] array = {13,22,7,69,71,50};
        selectionSort(array);
        System.out.println(Arrays.toString(array));
    }

}
