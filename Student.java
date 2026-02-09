import java.util.*;
public class Student {
        int roll_no;
        int marks;
        String name;
        
    Student( int roll_no, String name, int marks){
        this.roll_no = roll_no;
        this.name = name;
        this.marks = marks;
    }

     void show(){
            System.out.println( roll_no + " | " +name +" | " +marks +".");
        }

}