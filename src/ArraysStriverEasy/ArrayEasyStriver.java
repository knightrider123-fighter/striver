package ArraysStriverEasy;

import java.util.HashMap;
import java.util.Map;

public class ArrayEasyStriver {
    public static void main(String[] args) {
        int arr[] = {45, 12, 78, 3, 56, 89, 1, 34};
        int n=largestNumberIndex(arr);
        int m=secondLargest(arr);
        System.out.println("The Largest Element is "+arr[n]+" j=having index "+n);
        System.out.println("The Second Largest Element is "+arr[m]+" j=having index "+m);
        System.out.println("===========================");
        System.out.println(isSorted(arr));
        System.out.println("===========================");
        int arr3[] = {1, 1, 2, 2, 3, 4, 4, 5, 6, 6};
        removeDuplicate(arr3);
        System.out.println("===========================");
        int arr4[]= {1, 1, 2, 2, 3, 4, 4, 5, 6, 6};
        leftRotate(arr4,1);
        printArray(arr4);
        System.out.println("===========================");
        int arr5[] = {1, 0, 2, 0, 0, 3, 4};
        moveZeroAtEnd(arr5);
        System.out.println("===========================");
        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] arr2 = {2, 3, 4, 4, 5, 11, 12};
        printArray(unionArray(arr1,arr2));
        System.out.println("===========================");

        int arr234[] = {8, 2, 4, 5, 3, 7, 1};
        System.out.println("The missong number for arr234 is "+missingElement(arr234));
        int[] arr2343={1, 2, 3, 5};
        System.out.println("The missong number for arr234 is "+missingElement(arr2343));
        int[] arrOnes={1, 0, 1, 1, 0, 1} ;
        System.out.println("The consecutiveOnes "+consecutiveOnesInArray(arrOnes));
        int[] arrRepeated= {4,1,2,1,2};
        System.out.println(functionNotRepeating(arrRepeated));
        System.out.println(functionNotRepeating2(arrRepeated));
        int[] subArraySum= {10,5,2,7,1,9};
        System.out.println(longestSubArraySum(subArraySum,8));
        int arr6[]= {1,2,3,1,1,1,1};
        int xx=3;
        System.out.println("===========================");

        System.out.println(longestSubArraySum2(arr6,xx));


    }
    //Longest Sub arr for non positive number
    public static int longestSubArraySum2(int[] arr,int x) {
    	int res=0;
    	int sum=0;
    	Map<Integer,Integer> prefixSum=new HashMap<>();
    	for(int i=0;i<arr.length;i++) {
    		sum=sum+arr[i];
    		if(sum==x) {
    			res=Math.max(res, i+1);
    		}
    		int k=sum-x;
    		if(prefixSum.containsKey(k)) {
    			int len=i-prefixSum.get(k);
    			res=Math.max(res, len);
    		}
    		if(!prefixSum.containsKey(sum)) {
    			prefixSum.put(sum, i);
    		}
    		
    	}
    	
    	return res;
    }
    

    //Longest Sub-array satisfy the sum
    public static int longestSubArraySum(int[] arr,int x) {
    	int i=0;
    	int j=1;
    	int sum=arr[i];
    	int ans=0;
    	while(i!=arr.length&&j!=arr.length) {
    		
    		if(sum==x) {
    			ans=Math.max(ans, (j-i));
    			sum=sum-arr[i];
    			i++;
    		}else if(sum>x) {
    			sum=sum-arr[i];
    			i++;
    		}else {
    			sum=sum+arr[j];
    			j++;
    		}
    	}
    	return ans;
    }
    //12Number not repeating in array
    public static int functionNotRepeating2(int[] arr) {
    	// using frequency array
    	int res=-1;
    	int maxi=arr[0];
    	for(int i=1;i<arr.length;i++) {
    		maxi=Math.max(maxi, arr[i]);
    	}
    	int[] freqArray=new int[maxi+1];
    	for(int i=0;i<arr.length;i++) {
    		freqArray[arr[i]]=freqArray[arr[i]]+1;
    	}
    	for(int i=0;i<freqArray.length;i++) {
    		if(freqArray[i]==1) {
    			return i;
    		}
    	}
    	return res;
    }
    public static int functionNotRepeating(int[] arr) {
    	//optimal solution XOR operation a^a=0;
    	int res=arr[0];
    	for(int i=1;i<arr.length;i++) {
    		res=res^arr[i];
    	}
    	return res;
    }
    //11Count the consecutive one's
    public static int consecutiveOnesInArray(int[] arr){
        int res=0;
        int tempres=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                tempres++;
            }else{
                tempres=0;
            }
            res=max(res,tempres);
        }
        return res;
    }

    private static int max(int res, int tempres) {
        if(res>=tempres){
            return res;
        }
        return tempres;
    }

    //10 missing element in an array
    public static int missingElement(int[] arr){
        int size=arr.length;
        int sum0fArrayElement=0;
        for(int i=0;i<size;i++){
            sum0fArrayElement=sum0fArrayElement+arr[i];
        }

        int n=size+1;
        int sumOfNnumbers=(n)*(n+1)/2;
        return sumOfNnumbers-sum0fArrayElement;
    }
    //09 Union of 2 sorted Array
    public static int[] unionArray(int[] a,int[] b){
        int aSize=a.length;
        int bSize=b.length;
        int[] res=new int[aSize+bSize];
        int[] resTemp=new int[aSize+bSize];
        int i=0,j=0,k=0;
        while(i<aSize&&j<bSize){
            if(a[i]>=b[j]){
                resTemp[k]=b[j];
                j++;
                k++;
            }else{
                resTemp[k]=a[i];
                i++;
                k++;
            }
        }
        while(i<aSize){
            resTemp[k]=a[i];
            i++;
            k++;
        }

        while(j<bSize){
            resTemp[k]=b[j];
            j++;
            k++;
        }
        int index=0;
        res[index]=resTemp[0];
        for(int jk=1;jk<resTemp.length;jk++){
            if(res[index]!=resTemp[jk]){
                index++;
                res[index]=resTemp[jk];
            }
        }
        printArray(resTemp);
        return res;
    }

    //08 linear Search
    public static int linearSearch(int[] arr,int x){
        int res=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==x){
                res=i;
            }
        }
        return res;
    }

    //07 Move Zeros to End
    public static void moveZeroAtEnd(int[] arr){
        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                arr[k]=arr[i];
                k++;
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("");
    }
    //06 Left Rotate Array by K Places
    public static void leftRotateByK(int[] arr,int n){
        reverse(arr,0,n-1);
        reverse(arr,n,arr.length-1);
        reverse(arr,0,arr.length-1);
    }
    //05 Left Rotate Array by One
    public static void leftRotate(int[] arr,int n){
        reverse(arr,0,n-1);
        reverse(arr,n,arr.length-1);
        reverse(arr,0,arr.length-1);
    }

    private static void reverse(int[] arr, int i, int i1) {
        while(i<i1){
            int temp=arr[i];
            arr[i]=arr[i1];
            arr[i1]=temp;
            i++;
            i1--;
        }
    }

    //04 remove duplicate for sorted array
    public static void removeDuplicate(int[] arr){
        int k=0;
        for(int i=1;i< arr.length;i++){
            if(arr[k]!=arr[i]){
                k++;
                arr[k]=arr[i];
            }


    }
        for(int j=0;j<=k;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();}
    //03 Is array Sorted
    public static boolean isSorted(int[] arr){
        boolean res=true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return res;
    }
    //02 Index of second largest number
    public static  int secondLargest(int[] arr){
        int res=-1;
        int n=largestNumberIndex(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]<arr[n]){
                if(res==-1){
                    res=i;
                }else{
                    if(arr[res]<arr[i]){
                        res=i;
                    }
                }
            }
        }
        return res;
    }
    //01 Largest Number in an array
    public static int largestNumberIndex(int[] arr){
        int res=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>arr[res]){
                res=i;
            }
        }
        return res;
    }

    public static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }


}
