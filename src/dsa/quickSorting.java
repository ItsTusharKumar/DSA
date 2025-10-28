package dsa;

public class quickSorting {

    static void displayArr(int[] arr){
        for(int ans : arr){
            System.out.print(ans + " ");
        }
    }

    static void swap(int[] arr, int x, int y){
        int temp = arr[x];
        arr[x] = arr[y];
        arr[y] = temp;
    }

    static int partition(int[] arr, int st, int end){
        int pivot = arr[st];
        int elementCount = 0;
        for (int i = st+1; i <= end; i++) {
            if(arr[i] <= pivot) elementCount++;
        }
        int pvtIdx = st + elementCount;
        swap(arr, st, pvtIdx);
        int i = st; int j = end;
        while(i < pvtIdx && j > pvtIdx){
            while(arr[i] <= pivot) i++;
            while(arr[j] > pivot) j--;
            if(i < pvtIdx && j > pvtIdx){
                swap(arr, i, j);
                i++;
                j--;
            }
        }


        return pvtIdx;

    }

    static void quickSort(int[] arr, int st, int end){
        if(st >= end) return;
        int pi = partition(arr, st, end);
        quickSort(arr, st, pi-1);
        quickSort(arr, pi+1, end);
    }

    public static void main(String[] args) {
        int[] arr = {6,3,1,5,4};
        int n = arr.length;
        System.out.println("Array Before Sorting");
        displayArr(arr);
        System.out.println();
        quickSort(arr, 0, n-1);
        System.out.println("Array after sorting");
        displayArr(arr);
    }
}
