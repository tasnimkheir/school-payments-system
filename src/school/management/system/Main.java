package school.management.system;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Teacher lizzy = new Teacher(1,"Lizzy",500);
        Teacher mellisa = new Teacher (2,"Mellisa",700);
        Teacher steve = new Teacher(3,"steve",600);

        List<Teacher> teacherList = new ArrayList<>();
        teacherList.add(lizzy);
        teacherList.add(mellisa);
        teacherList.add(steve);

        Student maria = new Student(1,"Maria",4);
        Student carlos = new Student(2,"Carlos",12);
        Student miguel = new Student(3,"Miguel",5);

        List<Student>studentList=new ArrayList<>();

        studentList.add(maria);
        studentList.add(carlos);
        studentList.add(miguel);

        School ghs = new School(teacherList, studentList);

        Teacher megan = new Teacher(6, "Megan",900);
        ghs.addTeacher(megan);



        maria.payFees(5000);
        carlos.payFees(6000);
        System.out.println("GHS has earned $"+ ghs.getTotalMoneyEarned());

        System.out.println("---------Making school pay salary-----");
        lizzy.receiveSalary(lizzy.getSalary());
        System.out.println("GHS has spent for salary to "+lizzy.getName()+" and now has "+ghs.getTotalMoneyEarned());

        steve.receiveSalary(steve.getSalary());
        System.out.println("GHS has spent for salary to " + steve.getName()+" and now has $"+ghs.getTotalMoneyEarned());

        System.out.println(steve);

        mellisa.receiveSalary(mellisa.getSalary());

        System.out.println(mellisa);


    }

}
