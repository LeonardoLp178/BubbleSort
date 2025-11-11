import java.util.Arrays;

public class BubbleSort {

    public void sort(int [] arr){
        int n= arr.length;
        boolean swapped = false;

        for (int i = 0; i < n-1; i++){

            for (int j = 0; j < n-1-i; j++){
                swapped = false;
                if(arr[j] > arr[j+1] ){
                    //se realiza el intercambio
                    int temp=arr[j];//44
                    arr[j]=arr[j+1];//se hace el intercambio pero tiene el mismo valor
                    arr[j+1]=temp;//se pasa el valor de temporal al la siguiente posicion
                    swapped=true;
                }

            }
            if(!swapped){
                break;
            }

        }
        System.out.println("Arreglo ordenado");
        System.out.println(Arrays.toString(arr));
    }

}
