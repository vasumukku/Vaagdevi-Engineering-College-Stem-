package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class studentcontroller {
    @GetMapping("/test")
    String msg(Model model){
        String name = "my name is xyz";
        String intro = "i am working in edunet .. i am tech savy..";
        model.addAttribute("username",name);
        model.addAttribute("introduction", intro);
        return "user"; 

    }


    @GetMapping("/obj")
    String msg1(Model model){

        student s1 = new student(1, "vasu", "hyd");
        model.addAttribute("student1", s1);
        return "demo.html";
        
    }


    @GetMapping("/footer")
    String last(){
        return "footer.html";
    }




} 



 class student{
    private int id;
    private String name;
    private String location;
    public student(int id, String name, String location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    } 

    

    
 }

