package AAA_TELUSKO_JAVA;

class student{
    int rollno;
    String name;
    int marks;
}

public class Demo2 {
    static void main(String[] args) {
        student s1 = new student();
        s1.rollno=1;
        s1.name="Raju";
        s1.marks=99;

        student s2 = new student();
        s2.rollno=2;
        s2.name="Rani";
        s2.marks=97;

        student s3 = new student();
        s3.rollno=3;
        s3.name="kriti";
        s3.marks=90;

//        System.out.println(s1.name+" : "+ s1.marks);

        student [] students = new student[3];
        students[0]=s1;
        students[1]=s2;
        students[2]=s3;

//        for(int i=0;i<students.length;i++){
//            System.out.println(students[i].name+" : "+ students[i].marks +" : "+ students[i].rollno);
//        }

        for(student std: students ){
            System.out.println(std.name+" : "+ std.marks);
        }

    }
}
