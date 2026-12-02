class member_method{
    private int id=101;
    String name="Dharani"
    public int age=19;
private void displayId(){
    System.out.println("Student id:",id);
}
void displayName(){
    System.out.println("Student name:"+name);
}
public void displayAge(){
    System.out.println("Student Age:"+age);
}
public showPrivateData(){
    displayId();
}
}
public class Main{
    public static void main(strring[] args){
        Student s = new Student();
        s.displayName();
        s.displayAge();
        s.showPrivateData();
    }}


}
