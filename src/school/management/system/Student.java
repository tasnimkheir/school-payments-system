package school.management.system;
/*
This class is responsible for keeping track of student's fees, name, grade & fees paid.
*/

public class Student {
    private int id;
    private String name;
    private int grade;
    private int feesPaid;
    private int feesTotal;

    /*

    Fees for each student = 30 000 USD
    Fees aid initially is 0

     */

    public Student (int id, String name, int grade){
        this.feesPaid=0;
        this.feesTotal=30000;
        this.id=id;
        this.name=name;
        this.grade=grade;

    }

    // We are not going to alter the student's name, and id;
    //Used to update the student's grade

    public void setGrade(int grade){
        this.grade = grade;
    }

    // The school is going to receive the funds.
    // Add the fees to the fees paid.
    //Keep adding the fees to the feesPaid field.

    public void payFees(int fees){

        feesPaid +=fees;
        School.updateTotalMoneyEarned(fees);

    }

    //Return id of the student

    public int getId() {
        return id;
    }

    //Return name of the student

    public String getName() {
        return name;
    }

    //Return grade of the student

    public int getGrade() {
        return grade;
    }

    //Return fees paid by the student

    public int getFeesPaid() {
        return feesPaid;
    }

    //Return the total fees of the student

    public int getFeesTotal() {
        return feesTotal;
    }

    //Return the remaining fees

  public int getRemainingFees(){
        return feesTotal-feesPaid;
  }

    @Override
    public String toString() {
        return "Student's name:" + name+" Total fees paid so far: "+feesPaid;
    }
}

