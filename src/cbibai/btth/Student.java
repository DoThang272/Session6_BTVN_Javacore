package cbibai.btth;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private String major;

    public Student() {
    }

    public Student(String studentId, String studentName, int age, String major) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.major = major;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public void inputData(Scanner sc){
        System.out.println("Moi ban nhap ma sv: ");
        this.studentId = sc.nextLine();
        System.out.println("Moi ban nhap ten sv:");
        this.studentName = sc.nextLine();
        System.out.println("Moi ban nhap tuoi sv:");
        this.age = Integer.parseInt(sc.nextLine());
        System.out.println("Moi nhap chuyen nganh cua sinh vien");
        this.major = sc.nextLine();
    }
    public void displayData(){
        System.out.printf("Mã: %s - Tên: %s - Tuổi: %d\n",this.studentId,this.studentName, this.age);
        System.out.printf("Chuyên ngành: %s",this.major);
    }
}
