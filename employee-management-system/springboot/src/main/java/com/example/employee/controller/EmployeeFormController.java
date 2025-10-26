package com.example.employee.controller;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@CrossOrigin(origins="http://localhost:4200")
@Controller
public class EmployeeFormController {

    @Autowired
    private EmployeeRepository repo;

    private static final String UPLOAD_DIR = System.getProperty("user.dir")+ File.separator + "uploads" + File.separator;

    @GetMapping("/")
    public String openPage(){
        return "welcome";
    }

    @GetMapping("/employees/profile/{id}")
    public String profilePage(@PathVariable("id") Long id, Model model){
        Employee emp = repo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Invalid employee id: "+ id));
        model.addAttribute("employee", emp);
        return "employee_details";
    }

    @GetMapping("/employees")
    public String listEmployees(Model model){
        List<Employee> employees = repo.findAll();
        model.addAttribute("employees", employees);
        return "employee-list";
    }

    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model){
        Employee emp = repo.findById(id)
                .orElseThrow(()->new IllegalArgumentException("Invalid employee id: "+ id));
        model.addAttribute("employee", emp);
        return "form";
    }

    @GetMapping("/employee_form")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "form"; // this should match the HTML file name inside templates/
    }


    @PostMapping("/employee_form")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, @RequestParam("photo")MultipartFile file) throws IOException {

        String fileName = file.getOriginalFilename();

        file.transferTo(new File(UPLOAD_DIR + fileName));
    // save data to DB
        employee.setPhotoFileName(fileName);
        repo.save(employee);
        System.out.println("Received file: " + file.getOriginalFilename());
        System.out.println("File empty? " + file.isEmpty());
        System.out.println("Current working dir: " + System.getProperty("user.dir"));

        return "redirect:/employees";
    }

    @GetMapping("/search")
    public String showSearch(){
        return "search";
    }

    @PostMapping("/search")
    @ResponseBody
    public List<Employee> getEmployeeByFirstName(@RequestParam String firstName){
        return repo.findByFirstName(firstName); // we wrote @ResponseBody here because we wanted json data
    }

    @GetMapping("/delete")
    public String showDelete(){
        return "delete";
    }

    @PostMapping("/delete")
    public String deleteEmployeeById(@RequestParam Long id){
        repo.deleteById(id);
        return "success";
    }
}
