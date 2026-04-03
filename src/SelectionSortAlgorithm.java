

public class SelectionSortAlgorithm {
    public static void main(String[] args){
        int arr[]={24,5,7,2,3};
        printArray(arr);
        System.out.println("=======");
        selectionSortAlg(arr);
        System.out.println("=======");
        printArray(arr);
        System.out.println("-----------------");
        int arr2[]={24,5,7,2,3};
        bubbleSort(arr2);
        printArray(arr2);
        System.out.println("-----------------");
        int arr3[]={24,5,7,2,3};
        insertionSortAlgo(arr3);
        printArray(arr3);
        int arr4[]={24,5,7,2,3};
        mergeSort(arr4,0,4);
        printArray(arr4);

    }
    public static void mergeSort(int[] arr,int lb,int ub){
        if(lb<ub){
            int mid=(ub+lb)/2;
            mergeSort(arr,lb,mid);
            mergeSort(arr,mid+1,ub);
            merge(arr,lb,mid,ub);
        }
    }

    private static void merge(int[] arr, int lb, int mid, int ub) {
        int lengthOfArr1=mid-lb+1;
        int lengthOfArr2=ub-mid;

        int[] arrTemp1=new int[lengthOfArr1];
        int[] arrTemp2=new int[lengthOfArr2];

        for(int i=0;i<lengthOfArr1;i++){
            arrTemp1[i]=arr[i+lb];
        }

        for(int i=0;i<lengthOfArr2;i++){
            arrTemp2[i]=arr[i+mid+1];
        }
        System.out.println("temp Arr 1");
        printArray(arrTemp1);
        System.out.println("temp Arr 1");
        printArray(arrTemp2);
        int i=0;
        int j=0;
        int k=lb;
        while(i<lengthOfArr1&&j<lengthOfArr2){
            if(arrTemp1[i]>=arrTemp2[j]){
                arr[k]=arrTemp2[j];
                j++;
            }else{
                arr[k]=arrTemp1[i];
                i++;
            }
            k++;
        }

        while(i<lengthOfArr1){
            arr[k]=arrTemp1[i];
            i++;
            k++;
        }

        while(j<lengthOfArr2){
            arr[k]=arrTemp2[j];
            j++;
            k++;
        }

        for(int o=0;o<k;o++){
            System.out.print(arr[o]+" ");
        }
        System.out.println();
    }

    public static void insertionSortAlgo(int[] arr){
        for(int i=1;i<arr.length;i++){
            int temp=arr[i];
            int j=i-1;
            while(j>=0&&arr[j]>temp){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=temp;
        }
    }

    public static void selectionSortAlg(int[] arr){
        //For loop for the following
        for(int i=0;i<arr.length-1;i++){
            int minValue=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[minValue]){
                    minValue=j;
                }
            }
            if(i!=minValue){
                int temp=arr[i];
                arr[i]=arr[minValue];
                arr[minValue]=temp;
            }
            printArray(arr);
        }
    }

    public static void bubbleSort(int[] arr){
        boolean swapped;
        for(int i=0;i<arr.length;i++){
            swapped=false;
            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
    public static void swap(int[] arr,int i,int j){
        System.out.println("in swap");
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }

    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
