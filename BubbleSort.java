import java.util.*;
public class BubbleSort {
    public static int[] Bubble(int arr[]){    //[6,23,1,5]
        
        for(int i=0;i<arr.length-1;i++){
            for(int j=1;j<arr.length;j++){

            if(arr[i]<arr[j])
            {
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
            
        }
    }
        return arr;
    }

    public static void main(String[] args){
        int[] arr={6,23,4,8};
        System.out.println(Arrays.toString(Bubble(arr)));

    }
}
