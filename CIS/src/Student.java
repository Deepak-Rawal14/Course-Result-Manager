import java.util.*;

//A class for Student to perform all the function of Student
public class Student {
    String studentName;
    String studentRegistration;
    String studentEmail;
    String studentPassword;
    ArrayList<Double> marks;
    ArrayList<Integer> credits;

    //A constructor for Student class to create objects

    public Student(String sName, String sRegistration, String sEmail, String sPassword){
        studentName = sName;
        studentRegistration = sRegistration;
        studentEmail = sEmail;
        studentPassword = sPassword;
        marks = new ArrayList<>();
        credits = new ArrayList<>();
    }

    //A getter method to get the name of the student
    public String getStudentName(){
        return studentName;
    }

    //A getter method to get the Registration Number of the student

    public String getStudentRegistration(){
        return studentRegistration;
    }

    //A getter method to get the Email of the student

    public String getStudentEmail(){
        return studentEmail;
    }

    //A getter method to get the Password of the student

    public String getStudentPassword(){
        return studentPassword;
    }


    //A method to show existing results entries/history of the student
    public void showResultEntries(){
        for(Double mark: marks){
            System.out.println(mark);
        }
    }

    //A method to show the existing credits entries/history
    public void showCreditEntries(){
        for(Integer credit: credits){
            System.out.println(credit);
        }
    }

    /**A method to Request an academic counselling meeting with their course director by providing:
    *the meeting date and time, a brief description of the meeting purpose, and the type
    *of the meeting (i.e. online or in-person)
     **/
    public void requestMeeting(String date, String purpose, String type){
        System.out.println("Requested academic counselling meeting with course director on "+date+"for the purpose of "+purpose+ "Mode of meeting is "+type);
    }

    //A method to show the details of the student
    public void showStudentDetails(){
        System.out.println("Student Name: " +studentName);
        System.out.println("Student Registration Number: " +studentRegistration);
        System.out.println("Student Email: " +studentEmail);
        System.out.println("Student Marks: " +marks);
        System.out.println("Student Credits: " +marks);
    }
}
