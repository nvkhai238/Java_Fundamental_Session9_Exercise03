package presentation;

import module.Student;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();

        studentList.add(new Student(23127060, "Ninh Văn Khải", 20, 3.8));
        studentList.add(new Student(23127061, "Trần Văn Thắng", 21, 4.2));
        studentList.add(new Student(23127062, "Lê Minh Hoàng", 19, -0.5));

        System.out.println("====== DANH SÁCH SINH VIÊN ======");
        for (Student s : studentList) {
            s.printInfo();
        }

        System.out.println("=================================");
        System.out.println("Tổng số sinh viên được tạo: " + Student.getCount());
    }
}
