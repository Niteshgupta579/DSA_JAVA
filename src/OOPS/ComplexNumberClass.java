package OOPS;

class ComplexNumber{
    int x;
    int y;
    ComplexNumber(int x, int y){
        this.x =x;
        this.y =y;
    }
    void print(){
        System.out.println(x+ "+" +y+"i");
    }
}
public class ComplexNumberClass {
    public static void main(String[] args) {
      ComplexNumber z1 = new ComplexNumber(2,5);
    }
}
