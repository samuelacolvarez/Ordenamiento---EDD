package ordenamiento;

public class InsertionSort {
    public static<T extends Comparable <T>> void insertionSort(T[] array){
        for(int i = 1; i < array.length; i++){
            T llave = array[i];
            int j = i - 1; //Puntero que compara con lo demás
            while(j >= 0 && llave.compareTo(array[j]) > 0){
                array[j+1] = array[j];
                j--;
            }
            array[j+1] = llave;

        }
    }
}
