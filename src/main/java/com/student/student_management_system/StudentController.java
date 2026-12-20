
package com.student.student_management_system;

import java.util.List;
import com.student.student_management_system.dto.StudentRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // GET - Get All Students
    @GetMapping
    public List<Student> getStudents() {
        return studentService.getAllStudents();
    }
@PostMapping
public Student createStudent(@Valid @RequestBody StudentRequestDto dto) {

    Student student = new Student();

    student.setName(dto.getName());
    student.setEmail(dto.getEmail());
    student.setAge(dto.getAge());
    student.setCourse(dto.getCourse());

    return studentService.saveStudent(student);
}


    // GET - Get Student By ID
    
@GetMapping("/id/{id}")
public Student getStudentById(@PathVariable Integer id) {
    return studentService.getStudentById(id);
}

    @PutMapping("/{id}")
public Student updateStudent(
        @PathVariable Integer id,
        @Valid @RequestBody StudentRequestDto dto) {

    Student student = new Student();

    student.setName(dto.getName());
    student.setEmail(dto.getEmail());
    student.setAge(dto.getAge());
    student.setCourse(dto.getCourse());

    return studentService.updateStudent(id, student);
}

    // DELETE - Delete Student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
    @GetMapping("/pagination")
public Page<Student> getStudentsWithPagination(
        @RequestParam int page,
        @RequestParam int size,
        @RequestParam String sortBy,
        @RequestParam String direction) {

    return studentService.getStudentsWithPagination(
        page, size, sortBy, direction);
}


// SEARCH - Find Student By Name
@GetMapping("/search")
public List<Student> searchStudentByName(@RequestParam String name) {
    return studentService.searchStudentByName(name);
}

// FILTER - Find Students By Course
@GetMapping("/filter/course")
public List<Student> filterStudentByCourse(@RequestParam String course) {
    return studentService.filterStudentByCourse(course);
}

// FILTER - Find Students By Age
@GetMapping("/filter/age")
public List<Student> filterStudentByAge(@RequestParam Integer age) {
    return studentService.filterStudentByAge(age);
}

}

