class University{

void admitStudent(Student std_ref){
    std_ref.name="bol2";
}

static void swapStudents(Student s1, Student s2){
    Student temp=s1;
    s1=s2;
    s2=temp;
}
}

class Student{
    String name="lol2";
}

public class passbyvalue{

    public static void main(String[] args) {
        Student std = new Student();
        University SUST = new University();

        Student s1=new Student();
        Student s2=new Student();

        s1.name="jolly";
        s2.name="molly";

        System.out.println(s1.name+" "+s2.name);
        University.swapStudents(s1, s2);

        System.out.println(s1.name+" "+s2.name);


// System.out.println(std.name);

//         SUST.admitStudent(std);

//         System.out.println(std.name);

    }
}