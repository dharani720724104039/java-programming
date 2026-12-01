
//1,x,x^2..x^n
import java.util.Scanner;
class Power{
  int x,n;

Power(){
  Scanner sc =new Scanner(System.in);
  System.out.println("Enter value of x :");
   x=sc.nextInt();
  System.out.println("Enter value of n :");
   n=sc.nextInt();
  }
  void display(){
    int result =1;
  for(int i=1;i<=n;i++){
    result=result*x;
    System.out.println(result+" ");
}}
    
  class Main{
  public static void main(String args[]){
      Power p=new Power();
      p.display(); }
  }}
