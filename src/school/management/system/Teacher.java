package school.management.system;

// This class is responsible for keeping track of the teacher's name, id, salary.


public class Teacher {
    private int id;
    private String name;
    private int salary;
    private int salaryEarned;

    // Creates a new Teacher object.

    public Teacher (int id, String name, int salary){
        this.id = id;
        this.name=name;
        this.salary=salary;
        this.salaryEarned=0;
    }

    // This will return the id of the current teacher

    public int getId(){
        return id;
    }

    // This will return the name of the current teacher

    public String getName(){
        return this.name;
    }

    // This will return the salary of the current teacher

    public int getSalary(){
        return salary;
    }

    // Set the salary

    public void setSalary(int salary) {
        this.salary = salary;
    }

    //Adds to the salary
    //Removes from the total money earned to by the school
    // Adds to salary earned


    public void receiveSalary(int salary) {
        salaryEarned += salary;
        School.updateTotalMoneySpent(salary);
    }

        @Override
        public String toString() {
            return "Name of the teacher: "+name+" Total salary earned so far $"+salaryEarned;
        }



}
