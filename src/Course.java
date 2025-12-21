public class Course {

private String courseName;
private String instructor;
private Student[] students;

    public Course(String courseName, String instructor, int size) {
        this.courseName = courseName;
        this.instructor = instructor;
        students = new Student[size];
    }
    public void addStudent(Student s, int index) {
        students[index] =s;
    }

public double courseAverageGPA(){
    double sum =0;
    int count =0;

    for (Student s : students){
        if (s != null){
            sum += s.getGpa();
            count++;
        }
        }
        if (count ==0){
            return 0;
        }
        return sum / count;
    }
public Student highestCreditStudent(){
    Student best = null;

    for(Student s : students){
        if (s != null){
            if (best == null || s.getCredits() > best.getCredits()){
                best = s;
            }
        }
    }
    return best;
}
public String toString() {
    return "Course: " + courseName +
            ", Instructor: " + instructor +
            ", Average GPA: " + courseAverageGPA();
}
}
