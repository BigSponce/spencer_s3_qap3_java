package Problem1;

class CollegeStudent extends Student{

    protected String myMajor;
    protected int myYear;

    public CollegeStudent(String name, int age, String gender, String idNum, double gpa, String major, int year) {
        super(name, age, gender, idNum, gpa);

// initialize what's new to CollegeStudent
        myMajor = major;
        myYear = year;
}

// Getters
public String getMajor() {
    return myMajor;
}


public int getYear() {
    return myYear;
}

// Setters
public void setMajor(String major) {
    myMajor = major;
}

public void setYear(int year) {
    myYear = year;
}

@Override
public String toString() {
    return super.toString() + ", Major: " + myMajor + ", Year: " + myYear;
}
}
