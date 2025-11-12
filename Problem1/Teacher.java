package Problem1;

class Teacher extends Person {

    protected String mySubject; // Subject
    protected double mySalary; // salary; amount paid to the teacher 

    public Teacher(String name, int age, String gender, String subject, double salary) {
        super(name, age, gender);

// Initialize what's new to Teacher
        mySubject = subject;
        mySalary = salary;
}

// Getters
public String getSubject() {
    return mySubject;
}

public double getSalary() {
    return mySalary;
}

// Setters
public void setSubject(String subject) {
    mySubject = subject;
}

public void setSalary(double salary) {
    mySalary = salary;
}

// toString method using super reference
@Override
public String toString() {
    return super.toString() + ", Subject: " + mySubject + ", Salary: $" + mySalary;
}

}