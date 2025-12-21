public class Student {
    private String Name;
    private String ID;
    private String Major;
    private Double GPA;
    private Integer Credits;
public Student(String Name, String ID, String Major){
    this.Name = Name;
    this.ID = ID;
    this.Major =Major;
    this.GPA = 0.0;
    this.Credits = 0;
}
public String getName() { return Name;}
public String getID() { return ID;}
public String getMajor() { return Major;}
public double getGpa() {return GPA;}
public int getCredits() { return Credits;}

public void setName(String Name) { this.Name = Name;}
public void setId(String ID) { this.ID = ID; }
public void setMajor(String Major) { this.Major = Major;}

public void updateGPA(double newGPA) {
    this.GPA = newGPA;
}
public void addCredits(int c) {
    this.Credits += c;
}
public boolean isHonors() {
    return GPA >= 3.5;
}
public String toString() {
    return Name +" (" +ID +"),  GPA=" + GPA + ", Credits=" + Credits;
}

}

