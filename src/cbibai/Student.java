package cbibai;

import java.util.Scanner;

public class Student {


//    1> Fields\properties\attributes: Thuộc tính thể hiện đặc điểm của đối tượng
    private String studentId;
    private String studentName;
    private int age;
    private boolean sex;
    private float avg;
    private boolean status;
//    2. Contructors: Hàm khởi tạo các đối tượng từ lớp
    public Student(){
    }

    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
    }

    public Student(String studentId, String studentName, int age, boolean sex, float avg, boolean status) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.sex = sex;
        this.avg = avg;
        this.status = status;
    }
    //    3. Method: Các phương thức thể hiện hành vi của đối tượng
//    3.1 Getter/setter: truy cập thông tin thuộc tính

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

    public boolean isSex() {
        return sex;
    }

    public void setSex(boolean sex) {
        this.sex = sex;
    }

    public float getAvg() {
        return avg;
    }

    public void setAvg(float avg) {
        this.avg = avg;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

//    3.2 Methods thể hiện hành vi.
    public void helloTeacher(){
        System.out.println("Em chao thay!!!");
    }
    public int addNumber(int fNum, int sNum){
        int sumNum = fNum+ sNum;
        return sumNum;
    }
    public void inputData(Scanner scanner){
        System.out.println("Nhap vao ma sinh vien");
        this.studentId = scanner.nextLine();
        System.out.println("Nhap vao ten sinh vien");
        this.studentName = scanner.nextLine();

    }
    public void displayData(){
        System.out.printf("Ma sv: %s - tensv: %s - tuoi: %d\n" ,this.studentId,this.studentName );
    }






}
