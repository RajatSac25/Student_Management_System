import java.util.*;
public class StudentManagementSystem {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        while(true){
        
            System.out.print("Enter your roll_no:");
            int roll_no = sc.nextInt();
            sc.nextLine();
        
            System.out.print("Enter your name:");
            String name = sc.nextLine();

            System.out.print("Enter your marks:");
            int marks = sc.nextInt();
            sc.nextLine();

            Student s = new Student(roll_no, name, marks);
            students.add(s);
            
            System.out.print("Add more students? (Yes/No)");
            String choice = sc.nextLine();

            if(!choice.equalsIgnoreCase("Yes")){
                break;
            }
        }
        System.out.println("list of Student:");
        for(Student s : students){
            s.show();
        }
    }
}