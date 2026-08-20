import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
public class main {
    public static void main(String[] args) {
        ArrayList<Student> students=new ArrayList<>();
        readFile(students);
       Scanner sc = new Scanner(System.in);

while (true)
{
    System.out.println("\n===== Student Details Management System =====");
    System.out.println("1. Add Student");
    System.out.println("2. View Students");
    System.out.println("3. Update Student");
    System.out.println("4. Delete Student");
    System.out.println("5. Exit");
    System.out.print("Enter your choice: ");

    int choice = sc.nextInt();

    switch (choice)
    {
        case 1:
            addStudents(students);
            newFile(students);
             System.out.println("system currently has "+students.size()+" students" );
            break;
            case 2:
            displayStudents(students);
             System.out.println("system currently has "+students.size()+" students" );
            break;

        case 3:
            updateStudent(students);
            System.out.println("system currently has "+students.size()+" students" );
             break;

        case 4:
            deleteStudent(students);
             System.out.println("system currently has "+students.size()+" students" );
            break;

        case 5:
            System.out.println("Program closed.");
            sc.close();
            return;

        default:
            System.out.println("Invalid choice."); 
    }
  }
        
        }
        static void addStudents(ArrayList<Student> students)
      {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter Student Name: "); 
         String name=sc.nextLine();
         System.out.println("Enter Register Number: ");
         int regno=sc.nextInt();
         sc.nextLine();
         System.out.println("Enter Department: "); 
         String department=sc.nextLine();
         System.out.println("Enter Class Name: "); 
         String className=sc.nextLine();
         System.out.println("Enter Mark: ");
         int mark=sc.nextInt();
         System.out.println("Enter Attendance: "); 
         double attendance=sc.nextDouble();
         Student s=new Student(name,regno,department,className,mark,attendance);
         students.add(s);
      
        }
        static void updateStudent(ArrayList<Student> students)
{
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter Register Number to update: ");
    int regno = sc.nextInt();
    sc.nextLine();

    for (Student s : students)
    {
        if (s.registerno == regno)
        {
            System.out.println("Student found!");

            System.out.print("Enter New Name: ");
            s.name = sc.nextLine();

            System.out.print("Enter New Department: ");
            s.department = sc.nextLine();

            System.out.print("Enter New Class Name: ");
            s.className = sc.nextLine();

            System.out.print("Enter New Mark: ");
            s.mark = sc.nextInt();

            System.out.print("Enter New Attendance: ");
            s.attendance = sc.nextDouble();

            System.out.println("Student updated successfully.");

            newFile(students);
            return;
        }
    }

    System.out.println("Student not found.");
}
static void deleteStudent(ArrayList<Student> students)
{
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Register Number to delete: ");
    int regno = sc.nextInt();

    for (Student s : students)
    {
        if (s.registerno == regno)
        {
            students.remove(s);
            System.out.println("Student deleted successfully.");

            newFile(students);
            return;
        }
    }

    System.out.println("Student not found.");
}



        static void newFile(ArrayList<Student> students){
          try{
            FileWriter fw=new FileWriter("studentdata.txt");
            fw.write(String.format("%-15s %-15s %-15s %-15s %-10s %-12s%n",
              "name", "register No","Department", "Class", "Mark", "Attendance"));
              for(Student s: students){
                fw.write(String.format("%-15s %-15d %-15s %-15s %-10d %-12.1f%n",s.name,
                s.registerno,s.department,s.className,s.mark,s.attendance ));
              }
                 fw.close();
                    System.out.println("file Added Successfuly");

          } catch(IOException e){
              System.out.println("File error: "+ e.getMessage());
          }
        }
        static void readFile(ArrayList<Student> students)
{
    try
    {
        BufferedReader br = new BufferedReader(
                new FileReader("studentdata.txt"));

                   String line = br.readLine();   

                 while ((line = br.readLine()) != null)
        {
            String[] data = line.trim().split("\\s+");
            String name = data[0];
            int regno = Integer.parseInt(data[1]);
            String department = data[2];
            String className = data[3];
            int mark = Integer.parseInt(data[4]);
            double attendance = Double.parseDouble(data[5]);
            Student s = new Student(name, regno, department, className, mark, attendance);
            students.add(s);
        }
          br.close();
    }
    catch (IOException e)
    {
        System.out.println("File error: " + e.getMessage());
    }
}
      static void displayStudents(ArrayList<Student> students)
      {
            System.out.printf("%-15s %-15s %-15s %-15s %-10s %-12s%n",
              "name", "register No","Department", "Class", "Mark", "Attendance");
              for(Student s: students){
                System.out.printf("%-15s %-15d %-15s %-15s %-10d %-12.1f%n",s.name,
                s.registerno,s.department,s.className,s.mark,s.attendance );
              }
            }
      }
    

