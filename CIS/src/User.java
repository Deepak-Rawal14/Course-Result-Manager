import java.util.ArrayList;

//A class User to contain both Student and the CourseDirector
public class User {
    ArrayList<Student> students;
    ArrayList<CourseDirector> courseDirectors;

    //A constructor for the User class to create objects
    public User(Student student, CourseDirector courseDirector){
        students = new ArrayList<>();
        courseDirectors = new ArrayList<>();
    }

    //A method to login as a Student or CourseDirector
    public boolean login(String email, String password) {
        for (Student student : students) {
            if (student.getStudentEmail().equals(email) && student.getStudentPassword().equals(password)) {
                System.out.println("Login Successfully Student");
            }
        }
        for (CourseDirector courseDirector : courseDirectors) {
            if (courseDirector.cdEmail.equals(email) && courseDirector.cdPassword.equals(password)) {
                System.out.println("Login Successfully Course Director");
            }
        }
        return false;
    }

    //A method to add student
    public void addStudent(Student student) {
        students.add(student);
    }

    //A method to add courseDirector
    public void addCourseDirector(CourseDirector courseDirector){
        courseDirectors.add(courseDirector);
    }
}
