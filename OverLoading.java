package Polymorphism;

public class OverLoading {


    OverLoading(){
        System.out.println("Defalut Constructor called..");
    }
    OverLoading(String pop){
        System.out.println(pop);
    }
    public int add(int a , int b){
        return a+b;
    }
    public int add(int a , int b , int c , int d){
        return a+b+c+d;
    }
    public String add(String a , String b){
        return a+b;
    }

    static void main(String[] args) {
        OverLoading overload = new OverLoading();
        int sum = overload.add(4,5);
        overload.add("4","5");
        System.out.println(sum);
    }
}
