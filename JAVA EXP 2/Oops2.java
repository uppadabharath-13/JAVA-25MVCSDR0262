public class Oops2{
    String name;
    int id;
    String branch;
    Oops2(String n,int i,String b){
        name=n;
        id=i;
        branch=b;
    }
    void display(){
        System.out.println("student name:"+name);
        System.out.println("student id="+id);
        System.out.println("student branch="+branch);
        System.out.println("----------------------");
    }
    public static void main(String[] args){
        Oops2 s1=new Oops2("prasanna",513,"cse");
        Oops2 s2=new Oops2("swapna",514,"DS");
        Oops2 s3=new Oops2("kavya",515,"aiml");
        s1.display();
        s2.display();
        s3.display();
    }
}