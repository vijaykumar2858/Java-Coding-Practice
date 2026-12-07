// 7. Write a Java program to create an interface Sortable with a method sort() that sorts an array of integers in ascending order. Create two classes BubbleSort and SelectionSort that implement the Sortable interface and provide their own implementations of the sort() method.

interface Sortable {
       void sort(int[] arr);
}

class BubbleSort implements Sortable {
       public void sort(int[] arr) {
              int n = arr.length;

              for (int j = 0; j < n - 1; j++) {
                     for (int i = 0; i < n - i - 1; i++) {
                            if (arr[i] > arr[i + 1]) {
                                   int temp = arr[i];
                                   arr[i] = arr[i + 1];
                                   arr[i + 1] = temp;
                            }
                     }
              }
       }
}

class SelectionSort implements Sortable {
       public void sort(int[] arr) {
              int n = arr.length;

              // Outer loop for the current element
              for (int i = 0; i < n - 1; i++) {
                     int minIndex = i;
                     // Inner loop to find the minimum element in the unsorted part of the array
                     for (int j = i + 1; j < n; j++) {
                            if (arr[j] < arr[minIndex]) {
                                   minIndex = j;
                            }
                     }
                     // Swap arr[i] and arr[minIndex]
                     int temp = arr[i];
                     arr[i] = arr[minIndex];
                     arr[minIndex] = temp;
              }
       }
}

public class Seven {
       public static void main(String[] args) {
              int arr[] = { 4, 3, 7, 8, 1, 9, 0, 2, 5, 6 };
              BubbleSort bSort = new BubbleSort();
              bSort.sort(arr);
              System.out.println("Bubble Sort: ");
              printArray(arr);
              System.out.println();

              SelectionSort selectionSort = new SelectionSort();
              selectionSort.sort(arr);
              System.out.println("Selection Sort");
              printArray(arr);

       }

       private static void printArray(int[] arr) {
              for (int num : arr) {
                     System.out.print(num + " ");
              }
              System.out.println();
       }
}
