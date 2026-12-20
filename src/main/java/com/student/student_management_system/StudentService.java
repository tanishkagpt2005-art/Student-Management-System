
package com.student.student_management_system;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET - Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // POST - Save Student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // GET - Get Student By ID
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id
                ));
    }

    // PUT - Update Student
    public Student updateStudent(Integer id, Student student) {

        Student existingStudent = getStudentById(id);

        existingStudent.setName(student.getName());
        existingStudent.setAge(student.getAge());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setCourse(student.getCourse());

        return studentRepository.save(existingStudent);
    }

    // DELETE - Delete Student
    public void deleteStudent(Integer id) {

        Student student = getStudentById(id);

        studentRepository.delete(student);
    }
    // GET - Students with Pagination
public Page<Student> getStudentsWithPagination(
        int page, int size, String sortBy, String direction) {

    Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();

    Pageable pageable = PageRequest.of(page, size, sort);

    return studentRepository.findAll(pageable);
}

    // SEARCH - Find Student By Name
    public List<Student> searchStudentByName(String name) {
        return studentRepository.findByNameContainingIgnoreCase(name);
    }

    // FILTER - Find Students By Course
    public List<Student> filterStudentByCourse(String course) {
        return studentRepository.findByCourseIgnoreCase(course);
    }

    // FILTER - Find Students By Age
    public List<Student> filterStudentByAge(Integer age) {
        return studentRepository.findByAge(age);
    }

}

