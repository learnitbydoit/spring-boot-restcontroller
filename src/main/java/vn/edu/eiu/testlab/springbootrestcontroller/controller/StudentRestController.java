package vn.edu.eiu.testlab.springbootrestcontroller.controller;

import org.springframework.web.bind.annotation.*;
import vn.edu.eiu.testlab.springbootrestcontroller.exception.StudentException;
import vn.edu.eiu.testlab.springbootrestcontroller.entity.Student;
import vn.edu.eiu.testlab.springbootrestcontroller.initdata.InitStudentList;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api")
public class StudentRestController {
    private final InitStudentList initStudentList;

    public StudentRestController(InitStudentList initStudentList){
        this.initStudentList = initStudentList;
    }
    /*@PostConstruct //Sẽ thực thi ngay khi @RestController được chạm đến
    public void init(){
        students=new ArrayList<Student>();
        students.add(new Student("std1","Trương Nhất",2000,95));
        students.add(new Student("std2","Ngô Nhị",2003,85));
        students.add(new Student("std3","Phan Tam",2001,85));
        students.add(new Student("std4","Lý Tứ",2000,95));
    }*/
    //Lấy dữ liệu từ danh sách đã tạo
    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return initStudentList.getStudentList();
    }

    //Lấy dữ liệu từng sinh viên bằng @PathParameter thông qua Id của sinh viên
    @GetMapping("/students/{id}")
    public Student getStudentById(@PathVariable("id") String id) {
        int flag = 0;
        for(Student s:initStudentList.getStudentList()){
            if(s.getId().equalsIgnoreCase(id)){
                return s;
            }
        }
        if(flag == 0){
            throw new StudentException("Student not found!");
        }
        return null;
    }

    //Lấy sinh viên thông qua mã và năm sinh
    @GetMapping("students/{yob}/{gpa}")
    public List<Student> getStudentsByYob(@PathVariable("yob") int yob, @PathVariable("gpa") double gpa){
        List<Student> selectedStudents = new ArrayList<>();
        for(Student s:initStudentList.getStudentList()){
            if(s.getYob()==yob && s.getGpa()==gpa){
                selectedStudents.add(s);
            }
        }
        return selectedStudents;
    }
    //Lấy sinh viên thông qua thứ tự trong danh sách
    @GetMapping("/students/index/{index}")
    public Student getStudentByIndex(@PathVariable("index") int index) {
        Student selectedStudent = null;
        try {
            selectedStudent = initStudentList.getStudentList().get(index);
        }catch (IndexOutOfBoundsException e){
            throw new StudentException("This index is out of bound.");
        }
        return initStudentList.getStudentList().get(index);
    }
    /*@ExceptionHandler
    public ResponseEntity<ErrorResponse> catchError(StudentException e) {
        ErrorResponse er = new ErrorResponse(HttpStatus.NOT_FOUND.value(),e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(er);
    }
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> catchAllErrors(Exception e) {
        ErrorResponse er = new ErrorResponse(HttpStatus.BAD_REQUEST.value(),e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(er);
    }*/
}
