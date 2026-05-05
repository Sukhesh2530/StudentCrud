package com.example.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.ui.Model;
import java.util.List;
import java.time.LocalDate;


@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

}


@Entity
@Table(name = "students")
class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String email;
	private int age;
	private LocalDate dateOfBirth;
	private String gender;
	private String phoneNumber;
	private double gpa;
	private boolean isActive;

	Student(){}

	Student(String name, String email, int age, LocalDate dateOfBirth, String gender, String phoneNumber, double gpa, boolean isActive){
		this.name = name;
		this.email = email;
		this.age = age;
		this.dateOfBirth = dateOfBirth;
		this.gender = gender;
		this.phoneNumber = phoneNumber;
		this.gpa = gpa;
		this.isActive = isActive;
	}

	// Getters
	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public int getAge() {
		return age;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public String getGender() {
		return gender;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public double getGpa() {
		return gpa;
	}

	public boolean getIsActive() {
		return isActive;
	}

	// Setters
	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public void setGpa(double gpa) {
		this.gpa = gpa;
	}

	public void setIsActive(boolean isActive) {
		this.isActive = isActive;
	}

}

interface StudentRepository extends JpaRepository<Student, Long> {
	// JpaRepository provides basic CRUD operations
}

@Controller
@RequestMapping()
class StudentController {

	private final StudentRepository studentRepository;

	public StudentController(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	@GetMapping({"/", "/home"})
	public String home(Model model) {
		List<Student> students = studentRepository.findAll();
		model.addAttribute("students", students);
		return "home";
	}

	@GetMapping("/student-create")
	public String studentCreate(Model model) {
		Student student = new Student();
		model.addAttribute("student", student);
		model.addAttribute("formAction", "/student-create");
		model.addAttribute("formTitle", "Add New Student");
		model.addAttribute("submitLabel", "Add Student");
		return "student-create";
	}

	@PostMapping("/student-create")
	public String createStudent(Student student) {
		studentRepository.save(student);
		return "redirect:/";
	}

	@GetMapping("/student-view/{id}")
	public String studentView(@PathVariable("id") Long id, Model model) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}
		model.addAttribute("student", student);
		return "student-view";
	}

	@GetMapping("/student-edit/{id}")
	public String studentEdit(@PathVariable("id") Long id, Model model) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}
		model.addAttribute("student", student);
		model.addAttribute("formAction", "/student-edit/" + id);
		model.addAttribute("formTitle", "Edit Student");
		model.addAttribute("submitLabel", "Update Student");
		return "student-create";
	}

	@PostMapping("/student-edit/{id}")
	public String updateStudent(@PathVariable("id") Long id, Student studentForm) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}

		student.setName(studentForm.getName());
		student.setEmail(studentForm.getEmail());
		student.setAge(studentForm.getAge());
		student.setDateOfBirth(studentForm.getDateOfBirth());
		student.setGender(studentForm.getGender());
		student.setPhoneNumber(studentForm.getPhoneNumber());
		student.setGpa(studentForm.getGpa());
		student.setIsActive(studentForm.getIsActive());
		studentRepository.save(student);

		return "redirect:/student-view/" + id;
	}

	@GetMapping("/student-delete/{id}")
	public String deleteStudent(@PathVariable("id") Long id){
		Student student = studentRepository.findById(id).orElse(null);
		if (student != null) {
			studentRepository.delete(student);
		}
		return "redirect:/";
	}
	
}
