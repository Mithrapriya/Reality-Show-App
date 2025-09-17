import java.util.Scanner;

class Linkedlist
{
    
    Scanner scan =new Scanner(System.in);
    System.out.println("Enter the value of r:");
int r=scan.nextInt();

void area(){
    resulr=(Math.PI)*r*r;
}
public static void main(String[] args); {
    Linkedlist obj=new Linkedlist();
    System.out.println(obj.area);
}
}