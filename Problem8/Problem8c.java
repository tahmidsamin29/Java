package Problem8;

class Student {
    public double s1Grade;
    public double s2Grade;
    public double s3Grade;
    public double s4Grade;
    public double s5Grade;
    public double CGPA;

    Student(double s1Grade, double s2Grade, double s3Grade, double s4Grade, double s5Grade){
    this.s1Grade = s1Grade;
    this.s2Grade = s2Grade;
    this.s3Grade = s3Grade;
    this.s4Grade = s4Grade;
    this.s5Grade = s5Grade;
    }
   
    public double calculateCGPA(double s1Credit, double s2Credit, double s3Credit, double s4Credit, double s5Credit) {
        double CGPA = (s1Grade*s1Credit + s2Grade*s2Credit + s3Grade*s3Credit + s4Grade*s4Credit + s5Grade*s5Credit) / (s1Credit + s2Credit + s3Credit + s4Credit + s5Credit);
        return  CGPA;
    }

    
}

public class Problem8c {
    public static void main(String[] args) {
        double s1Credit = 3.0;
        double s2Credit = 3.0;
        double s3Credit = 3.0;
        double s4Credit = 1.5;
        double s5Credit = 2.0;

        double[][] studentGrades = {{4.0, 3.75, 3.5, 4.0, 3.75},{4.0, 4.0, 4.0, 4.0, 4.0}, {3.0, 3.75, 3.5, 3.25, 3.75}, {2.5, 3.75, 3.5, 2.75, 3.75}, {4.0, 4.0, 3.5, 4.0, 3.75}};
        

        Student s1 = new Student(studentGrades[0][0], studentGrades[0][1],studentGrades[0][2], studentGrades[0][3], studentGrades[0][4]);
        Student s2 = new Student(studentGrades[1][0], studentGrades[1][1],studentGrades[1][2], studentGrades[1][3], studentGrades[1][4]);
        Student s3 = new Student(studentGrades[2][0], studentGrades[2][1],studentGrades[2][2], studentGrades[2][3], studentGrades[2][4]);
        Student s4 = new Student(studentGrades[3][0], studentGrades[3][1],studentGrades[3][2], studentGrades[3][3], studentGrades[3][4]);
        Student s5 = new Student(studentGrades[4][0], studentGrades[4][1],studentGrades[4][2], studentGrades[4][3], studentGrades[4][4]);

        s1.CGPA = s1.calculateCGPA(s1Credit, s2Credit, s3Credit, s4Credit, s5Credit);
        s2.CGPA = s2.calculateCGPA(s1Credit, s2Credit, s3Credit, s4Credit, s5Credit);
        s3.CGPA = s3.calculateCGPA(s1Credit, s2Credit, s3Credit, s4Credit, s5Credit);
        s4.CGPA = s4.calculateCGPA(s1Credit, s2Credit, s3Credit, s4Credit, s5Credit);
        s5.CGPA = s5.calculateCGPA(s1Credit, s2Credit, s3Credit, s4Credit, s5Credit);

        System.out.println("CGPA of 1st student : "+ s1.CGPA);
        System.out.println("CGPA of 2nd student : "+ s2.CGPA);
        System.out.println("CGPA of 3rd student : "+ s3.CGPA);
        System.out.println("CGPA of 4th student : "+ s4.CGPA);
        System.out.println("CGPA of 5th student : "+ s5.CGPA);


        
    }
}
