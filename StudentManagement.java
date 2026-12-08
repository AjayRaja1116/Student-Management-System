import java.util.*;

class Student
{
    int id;
    String name;
    String department;
    int marks;

    Student(int id,String name,String department,int marks)
    {
        this.id=id;
        this.name=name;
        this.department=department;
        this.marks=marks;
    }

    void display()
    {
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Department: "+department);
        System.out.println("Marks: "+marks);
    }
}

class StudentMangement
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();
        int choice;
        do
        {
            System.out.println("1.Add");
            System.out.println("2.View");
            System.out.println("3.Search");
            System.out.println("4.Update");
            System.out.println("5.Delete");
            System.out.println("6.Exit");
            System.out.print("Enter your choice: ");
            choice=Integer.parseInt(sc.nextLine());
            try
            {
                switch(choice)
                {
                    case 1:
                        System.out.print("Enter id: ");
                        int id=Integer.parseInt(sc.nextLine());
                        for(Student student: students)
                        {
                            if(student.id==id)
                            {
                                System.out.println("Student already exists");
                            }
                        }
                        System.out.print("Enter name: ");
                        String name=sc.nextLine();
                        System.out.print("Enter department: ");
                        String department=sc.nextLine();
                        System.out.print("Enter marks: ");
                        int marks=Integer.parseInt(sc.nextLine());
                        Student s=new Student(id,name,department,marks);
                        students.add(s);
                    break;
                    case 2:
                        if(students.isEmpty())
                        {
                            System.out.println("Student not found");
                        }
                        else
                        {
                            for(Student student:students)
                            {
                                System.out.println("Student details");
                                student.display();
                            }
                        }
                    break;
                    case 3:
                        System.out.print("Enter student id: ");
                        int search=Integer.parseInt(sc.nextLine());
                        boolean find=false;
                        for(Student student:students)
                        {
                            if(student.id==search)
                            {
                                System.out.println("Student details");
                                student.display();
                                find=true;
                                break;
                            }
                        }
                        if(!find)
                        {
                            System.out.println("Student not found");
                        }
                    break;
                    case 4:
                        System.out.print("Enter student id: ");
                        int update=Integer.parseInt(sc.nextLine());
                        boolean up=false;
                        for(Student student:students)
                        {
                            if(student.id==update)
                            {
                                System.out.println("Update student details ");
                                System.out.println("Enter student id: ");
                                student.id=Integer.parseInt(sc.nextLine());
                                System.out.println("Enter name: ");
                                student.name=sc.nextLine();
                                System.out.println("Enter department: ");
                                student.department=sc.nextLine();
                                System.out.println("Enter marks: ");
                                student.marks=Integer.parseInt(sc.nextLine());
                                up=true;
                                break;
                            }
                        }
                        if(up)
                        {
                            System.out.println("Details updated");
                        }
                        else
                        {
                            System.out.println("Student not found");
                        }
                    break;
                    case 5:
                        System.out.print("Enter student id: ");
                        int deleted=Integer.parseInt(sc.nextLine());
                        boolean delete=false;
                        for(Student student:students)
                        {
                            if(student.id==deleted)
                            {
                                students.remove(student);
                                delete=true;
                                break;
                            }
                        }
                        if(delete)
                        {
                            System.out.println("Student deleted");
                        }
                        else
                        {
                            System.out.println("Student not found");
                        }
                    break;
                    case 6:
                        System.out.print("Thank you");
                    break;
                }
            }
            catch(Exception e)
            {
                System.out.println("Invalid Input");
            }
        }while(choice!=6);
    }
}