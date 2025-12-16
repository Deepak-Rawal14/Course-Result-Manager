
//Main class to perform all actions/functions
public class Main {
    public static void main(String[] args) {
        // Create a new user
        User user = new User(null, null);

        //Create a new student
        Student Deepak = new Student("Deepak", "123456", "Deepak@uni.strath.ac.uk", "Deepak123");

        //A method to add the student to the user
        user.addStudent(Deepak);

        //A method to create a new course director
        CourseDirector Kostas = new CourseDirector("Kostas", "Kostas@strath.ac.uk", "kostas123");

        //A method to add the course director to the user
        user.addCourseDirector(Kostas);

        //A method for login for student
        if (user.login("Deepak@uni.strath.ac.uk", "Deepak123")) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed.");
        }

        //A method for login for Course Director
        if (user.login("Kostas@strath.ac.uk", "kostas123")) {
            System.out.println("Login successful!");
        } else {
            System.out.println("Login failed.");
        }

        //A method to show all students
        System.out.println("All students:");
        for (Student student : user.students) {
            System.out.println(student.getStudentName());
        }

        //A method to show all course directors
        System.out.println("All course directors:");
        for (CourseDirector courseDirector : user.courseDirectors) {
            System.out.println(courseDirector.cdName);
        }

        //A method to show student details
        Deepak.showStudentDetails();

        //A method to update student result
        Kostas.updateResult(Deepak, 85.0);
        System.out.println("Updated student marks: " + Deepak.marks);

        //A method to show student result
        System.out.println("Student result:");
        Kostas.showStudentResult(Deepak);

        //A method to filter students by pass or fail
        System.out.println("Students who passed:");
        Kostas.filterStudentsByPassOrFail("Pass");

        System.out.println("Students who failed:");
        Kostas.filterStudentsByPassOrFail("Fail");

        //A method to search for a student by registration number
        Student Zee = Kostas.searchStudent("123456", user.students);
        if (Zee != null) {
            System.out.println("Found student: " + Zee.getStudentName());
        } else {
            System.out.println("Student not found");
        }
    }
}