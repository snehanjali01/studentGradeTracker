package com.studentgrade;

import java.util.ArrayList;

abstract class User {

    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void getRole();
    public abstract void getDetails();
}

class Instructor extends User {

    ArrayList<String> courses = new ArrayList<>();

    Instructor(int id, String name, ArrayList<String> courses){
        super(id, name);
        this.courses = courses;
    }

    @Override
    public void getRole(){
        System.out.println("Role: Instructor");
    }

    @Override
    public void getDetails(){
        System.out.println("ID: " + id + " | Name: " + name + " | Courses: " + courses);
    }

    public void assignGrade(Student s, String grade){
        if (courses.containsAll(s.picked)) {
            s.setGrade(grade);
        } else{
            System.out.println("Warning: " + s.name + " has courses outside instructor's list.");
            s.setGrade(grade);
        }
    }
}

class Student extends User {

    ArrayList<String> picked = new ArrayList<>();
    private String grade;

    Student(int id, String name, ArrayList<String> picked) {
        super(id, name);
        this.picked = picked;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getGrade() {
        return grade;
    }

    @Override
    public void getRole(){
        System.out.println("Role: Student");
    }

    @Override
    public void getDetails(){
        System.out.println("ID: " + id + " | Name: " + name + " | Courses: " + picked + " | Grade: " + grade);
    }
}

class School {

    String schoolName;
    ArrayList<Student> students = new ArrayList<>();
    Instructor instructor;

    School(String schoolName, Instructor instructor) {
        this.schoolName = schoolName;
        this.instructor = instructor;
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void showAllDetails() {
        System.out.println("\n===== " + schoolName + " =====");
        instructor.getRole();
        instructor.getDetails();
        System.out.println("\n--- Student Details ---");
        for (Student s : students) {
            s.getDetails();
        }
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.id == id) return s;
        }
        System.out.println("Student with ID " + id + " not found.");
        return null;
    }
}

class StudentGrade {
    public static void main(String[] args) {

        ArrayList<String> courses = new ArrayList<>();
        courses.add("Java");
        courses.add("Python");
        courses.add("Django");
        courses.add("SpringBoot");
        courses.add("SQL");
        courses.add("AI");
        courses.add("C++");
        courses.add("NoSQL");

        Instructor instructor = new Instructor(101, "Jack", courses);

        ArrayList<String> p1 = new ArrayList<>();
        p1.add("Java");
        p1.add("SpringBoot");
        Student s1 = new Student(1, "Steve", p1);

        ArrayList<String> p2 = new ArrayList<>();
        p2.add("Python");
        p2.add("SQL");
        Student s2 = new Student(2, "Dustin", p2);

        ArrayList<String> p3 = new ArrayList<>();
        p3.add("Java");
        p3.add("SQL");
        Student s3 = new Student(3, "Will", p3);

        ArrayList<String> p4 = new ArrayList<>();
        p4.add("Java");
        p4.add("NoSQL");
        Student s4 = new Student(4, "Eleven", p4);

        ArrayList<String> p5 = new ArrayList<>();
        p5.add("AI");
        p5.add("SQL");
        Student s5 = new Student(5, "Lucas", p5);

        School school = new School("Hawkins Institute", instructor);
        school.addStudent(s1);
        instructor.assignGrade(s1, "A++");
        school.addStudent(s2);
        instructor.assignGrade(s2, "B");
        school.addStudent(s3);
        instructor.assignGrade(s3, "A+");
        school.addStudent(s4);
        instructor.assignGrade(s4, "C");
        school.addStudent(s5);
        instructor.assignGrade(s5, "F");

        school.showAllDetails();

    }
}
