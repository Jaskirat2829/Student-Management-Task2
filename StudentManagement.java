import java.lang.reflect.Array;
import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    public Student(int id, String name, double marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
    public String toString(){
        return "ID: " + id + " Name: " + name + " Marks: " + marks;
    }
}
public class StudentManagement{
    public static ArrayList<Student> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while(true){
            System.out.println("1. Add Student 2. View Student 3. Update Student 4. Delete Student 5. Exit");
            int choice = sc.nextInt();
            if(choice == 5){
                System.out.println("Thank you for using Student Management System!");
                break;
            }
            else if(choice==1){
                addStudent();
            }
            else if(choice==2){
                viewStudent();
            }
            else if(choice==3){
                updateStudent();
            }
            else if(choice==4){
                deleteStudent();
            }
        }
    }

    public static void addStudent(){
        System.out.println("ID:");
        int id = sc.nextInt();
        sc.nextLine(); 
        System.out.println("Name:");
        String name = sc.nextLine();
        System.out.println("Marks:");
        String marksInput = sc.nextLine();
        double marks = Double.parseDouble(marksInput);
        list.add(new Student(id,name,marks));
    }
    public static void viewStudent(){
        for(Student s: list){
            System.out.println(s);
        }
    }
    public static void updateStudent(){
        System.out.println("Enter Student ID to update:");
        int id = sc.nextInt();
        for (Student s: list){
            if(s.id ==id ){
                System.out.println("Enter new Name:");
                String name = sc.next();
                System.out.println("Enter new Marks:");
                double marks = sc.nextDouble();
                s.name = name;
                s.marks = marks;
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student with ID " + id + " not found.");
    }
    public static void deleteStudent(){
        System.out.println("ENter Student ID to delete:");
        int id = sc.nextInt();
        list.removeIf(s -> s.id == id);
        System.out.println("Student deleted successfully if ID existed.");
    }
}