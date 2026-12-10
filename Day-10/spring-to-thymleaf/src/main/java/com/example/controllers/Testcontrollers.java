package com.example.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Testcontrollers {
    @GetMapping("/user")
    String student(){
        return "hello user route is calling ...";
    }


    @GetMapping("/page")

    String top(){
        return "demo.html";
    }


    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    // @GetMapping("/home")
    // public String home1() {
    //     return "home";
    // }

    @GetMapping("")
	String getHome(Model model )
	{
		String name  = "vasu";
		String city = "nellore";
		// model.addAttribute("name",name);
		// model.addAttribute("city",city);
		Student s1 = new Student(1, "ravi", 98765456, "bangalore");
		Student s2 = new Student(2, "ganesh", 98765456, "bangalore");
		model.addAttribute("student", s1);

		return "demo";
	}

}

class Student {
    int id;
	String name;
	int mobile;
	String email;
    public Student(int id, String name, int mobile, String email) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getMobile() {
        return mobile;
    }
    public String getEmail() {
        return email;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setMobile(int mobile) {
        this.mobile = mobile;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    
}