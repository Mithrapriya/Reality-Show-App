
import java.util.*;
public class SelectionSort 
{
    public static int[] Selection(int arr[])
    {
        
       
          for(int i=0;i<arr.length-1;i++){   // [10,6,8,20]
                  int min= i;
                  for(int j=i+1;j<arr.length;j++){
                    if(arr[j]<arr[min]){
                        min=j;
                    }
                  }                         
             
               int temp=arr[min];
               arr[min]=arr[i];
               arr[i]=temp;
               
             }

          
      return arr;
            }
    
    
      public static void main (String[] args){
         int[] arr={10,6,8,20};
         System.out.println(Arrays.toString(Selection(arr)));
    }

  }

