import java.util.ArrayList;
//A class for Course Director to perform all the function of Course Director
public class CourseDirector {
    String cdName;
    String cdEmail;
    String cdPassword;
    ArrayList<Student> students;

    //A constructor for CourseDirector class to create objects
    public CourseDirector(String courseDirectorName, String courseDirectorEmail, String courseDirectorPassword){
        cdName = courseDirectorName;
        cdEmail = courseDirectorEmail;
        cdPassword = courseDirectorPassword;
        students = new ArrayList<>();
    }




    //A method to show the full list of students registered on the course
    public void showStudents(){
        for(Student student : students){
            System.out.println(student.getStudentName());
        }
    }

    //A method to show the  full details of results/marks
    public void showStudentResult(Student student){
        student.showResultEntries();
    }

    //A method to Search for a particular student by registration number
    public Student searchStudent(String registrationNumber, ArrayList<Student> students){
        for(Student student: students){
            if(student.getStudentRegistration().equals(registrationNumber)){
                return student;
            }
        }
        return null;
    }

    //A method to Update/edit results/marks on a per-student basis
    public void updateResult(Student student, Double mark){
        student.marks.add(mark);
    }

    //A method to Filter students by “pass/fail” results/marks
    public void filterStudentsByPassOrFail(String filter){
        for(Student student: students){
            if(filter.equals("Pass")){
                if (!student.marks.isEmpty() && student.marks.getFirst() > 55){
                    System.out.println(student.getStudentName() + " pass");
                }
            } else if (filter.equals("Fail")){
                if (!student.marks.isEmpty() && student.marks.getFirst() < 55){
                    System.out.println(student.getStudentName() + " fail");
                }
            } else {
                System.out.println("Choose appropriate option!");
            }
        }
    }
}
