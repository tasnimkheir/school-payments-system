package school.management.system;

//Many teachers, many students,
//Implement teachers and students using an ArrayList


import java.util.List;

public class School {

    private List<Teacher> teachers;
    private List <Student> students;
    private static int totalMoneyEarned;
    private static int totalMoneySpent;

    //New school object is created
    //teachers is a list of teachers in school
    //students is a list of studensts in school

    public School(List<Teacher> teachers, List<Student> students) {
        this.teachers = teachers;
        this.students = students;
        totalMoneyEarned=0;
        totalMoneySpent=0;
    }

    //Returns the list of teachers in the school

    public List<Teacher> getTeachers() {
        return teachers;
    }

    //Adds a teacher to the school

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    //Returns list of students in the school

    public List<Student> getStudents() {
        return students;
    }

    //Adds a student to the school

    public void addStudent(Student student) {
        students.add(student);
    }

    //Return the total money earned by the school

    public int getTotalMoneyEarned() {
        return totalMoneyEarned;
    }

    // Adds the total money earned by the school

    public static void updateTotalMoneyEarned(int MoneyEarned) {
       totalMoneyEarned +=MoneyEarned;
    }

    //Returns the total money spent by the school

    public int getTotalMoneySpent() {
        return totalMoneySpent;
    }

    // Update the money spent by the school which is the salary given by the school to its teachers

    public static void updateTotalMoneySpent(int moneySpent) {

        //The code below is like saying totalMoneyEarned=totalMoneyEarned-moneySpent
        totalMoneyEarned -=moneySpent;
    }
}
