public class Generic {// varargs using Array
    public static <T> addition(<t> v[]){
        for(int i:v){
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static int display(int ... v){// varargs using elipse
        int sum=0;
       for(int i=0;i<v.length;i++) sum+=v[i];
       return sum;
    }
    public static void display(Object ... obj){// varargs using Object
       for(Object i:obj){
            System.out.print(i + " ");
        }
        System.out.println(); 
    }

    public static void main(String[] args) {
        int x[]={1,2,3,4};
        int Y[]={};
        String A[]={"hello","world"};
        
        addition(x);
        addition(Y);
        System.out.println(display(x));
        display("string",1,3);
    }
}
