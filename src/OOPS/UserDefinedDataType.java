package OOPS;

public class UserDefinedDataType {
    public static class Student{
        String name;
        int roll_no;
        double cgpa;
    }
    public static void main(String[] args){
        Student s = new Student();
        s.name ="Khushi";
        s.roll_no =45;
        s.cgpa =8.9;

        Student s2 = new Student();
        s2.name="rahul";
        s2.roll_no=34;
        s2.cgpa=9.2;
        System.out.println(s2.name+  + s2.roll_no);
        System.out.println(s.name);
    }
}
