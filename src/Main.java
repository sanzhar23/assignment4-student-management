public class Main {
    public static Student getTopStudent(Student[] arr){
        Student top = null;
        for (Student s : arr){
            if (s == null){
                continue;
            }
            if (top == null || s.getGpa() > top.getGpa()){
                top = s;
            }
        }
        return top;
    }
    public static int countHonors(Student[] arr){
        int count = 0;
        for (Student s : arr){
            if (s != null && s.isHonors()){
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr){
        int total = 0;
        for (Student s : arr){
            if (s != null) total += s.getCredits();
        }
        return total;
    }

    public static void main(String[] args){
        Student student1 = new Student("Айгерим", "A01", "Computer Science");
        Student student2 = new Student("Санжар", "A02", "Software Engineering");
        Student student3 = new Student("Алия", "A03", "Finance");
        Student student4 = new Student("Ержан", "A04", "Computer Science");
        Student student5 = new Student("Арсен", "A05", "Data Science");

        student1.updateGPA(3.8);
        student1.addCredits(90);

        student2.updateGPA(3.6);
        student2.addCredits(105);

        student3.updateGPA(3.3);
        student3.addCredits(75);

        student4.updateGPA(3.9);
        student4.addCredits(120);

        student5.updateGPA(3.7);
        student5.addCredits(95);
        System.out.println("Student");
        System.out.println(student1);
        System.out.println(student2);
        System.out.println(student3);
        System.out.println(student4);
        System.out.println(student5);

        Course psyCourse = new Course("Psychology", "Askar", 5);
        psyCourse.addStudent(student1, 0);
        psyCourse.addStudent(student2, 1);
        psyCourse.addStudent(student3, 2);
        psyCourse.addStudent(student4, 3);
        psyCourse.addStudent(student5, 4);

        Student[] students = {student1, student2, student3, student4, student5};
        Student topStudent = getTopStudent(students);

        System.out.println(psyCourse);
        System.out.println("Highest credit student: " + psyCourse.highestCreditStudent());
        System.out.println("Course average GPA: " + psyCourse.courseAverageGPA());

        if (topStudent != null){
            System.out.println("Top studentt: " + topStudent);
        } else{
            System.out.println("Top student: null");
        }
        System.out.println("Honors students count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

    }

}
