package com.nit.StudentManagementSystemApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nit.StudentManagementSystemApp.entity.Student;
import com.nit.StudentManagementSystemApp.service.StudentService;

@Controller
public class StudentController 
{
	@Autowired
   StudentService service;
	
	@GetMapping("/")
	public String showNewForm(Model model)
	{
		model.addAttribute("students",service.getAllStudent());
		return "index";
		
	}
	
	@GetMapping("/showNewStudentForm")
	public String showNewStudentForm(Model model)
	{
		Student student=new Student();
		model.addAttribute("student", student);
		return "new_student";
	}
	
	@PostMapping("/saveStudent")
	public String saveStudent(@ModelAttribute("student") Student s)
	{
		service.saveStudent(s);
		return "redirect:/";
		
	}
	
	@GetMapping("/showFormForUpdate/{id}")
	public String showUpdatedForm(@PathVariable int id,Model model)
	{
		Student s=service.getStudentById(id);
		model.addAttribute("student",s);
		return "update_student";
	}
	
	@PostMapping("/updateStudent")
	public String updateStudent(@ModelAttribute Student s) {
	    service.updateStudent(s.getId(), s);
	    return "redirect:/";
	}
	
	
	@GetMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable int id)
	{
		service.deleteStudent(id);
		return "redirect:/";
	}
}