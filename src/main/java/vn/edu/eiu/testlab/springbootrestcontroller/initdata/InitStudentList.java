package vn.edu.eiu.testlab.springbootrestcontroller.initdata;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import vn.edu.eiu.testlab.springbootrestcontroller.entity.Student;

import java.util.ArrayList;
import java.util.List;
@Component
public class InitStudentList {
    private List<Student> studentList = new ArrayList<>();

    @PostConstruct
    public void init(){
        studentList.add(new Student("std1","Trương Nhất",2000,95));
        studentList.add(new Student("std2","Ngô Nhị",2003,85));
        studentList.add(new Student("std3","Phan Tam",2001,85));
        studentList.add(new Student("std4","Lý Tứ",2000,95));
        System.out.println("The list of students was initialized successfully");
    }

    public List<Student> getStudentList(){
        return studentList;
    }
}
