
//1+1/x+1/x^2...1/x^n
import java.util.*;

public class parameterized_1_3 {
    int x,n;
   parameterized_1_3(int a,int b){
       x=a;
       n=b;

   } 
   void display(){
    double sum=1.0;
    double power=1.0;
    for(int i=1;i<=n;i++){
     power=power*x;
    sum=sum+1.0/power;}
   System.out.println(sum);
    }}

  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter x:");
    int x=sc.nextInt();
    System.out.println("Enter n:");
    int n=sc.nextInt();
    parameterized_1_3 obj=new parameterized_1_3(x,n);
    obj.display();
  }
}
