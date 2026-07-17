class Student
{
    int rollno;
    String name;
    int marks;
}
public class objarray 
{
    public static void main(String args[])
    {
        Student s1=new Student();
        s1.rollno=315;
        s1.name="eswar";
        s1.marks=99;
        System.out.println("I");
        System.out.println("I");

        Student s2=new Student();
        s2.rollno=316;
        s2.name="maggie";
        s2.marks=98;

        Student s3=new Student();
        s3.rollno=317;
        s3.name="honey";
        s3.marks=100;
        Student students[]=new Student[3];
        students[0]=s1;
        students[2]=s2;
        students[1]=s3;

        /*  for(int i=0;i<students.length;i++)
        {
            System.out.println(students[i].rollno + ")" + students[i].name + ":" + students[i].marks);
        }*/
       
    for(Student stud : students)
    {
        System.out.println(stud.rollno + " )" + stud.name + " :" + stud.marks);
    }
}
    
}
