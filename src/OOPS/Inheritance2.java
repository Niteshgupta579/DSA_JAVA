package OOPS;

class Animal {
    void sound(){
        System.out.println("Animal is maks a sound");
    }}
    class dog extends Animal {
        void sound(){
            System.out.println("dog braks");
        }
    }
    class Cat extends Animal{
        void sound(){
            System.out.println("Cat MEws");
        }
    }
    class  cow extends Animal{
        void sound(){
            System.out.println("cat Eating");
        }
    }

public  class Inheritance2 {
    public static void main(String[] args) {
        Animal a;
        a = new dog();
        a.sound();
        a = new Cat();
        a.sound();
        a = new cow();
        a.sound();

    }
}
