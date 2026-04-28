package com.example.myfirstproject;
import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller{
    ArrayList<String> students = new ArrayList<>();
      public controller() {
        students.add("Yogesh");
        students.add("Raj");
    }
    @GetMapping("/hello")
    public String hello() {
        return "Yogesh likes raj";
    }

    @GetMapping("/students")
    public ArrayList<String> getStudents() {
        return students;
    }

    @PostMapping("/sendstudent")
    public String sendStudent() {
        return students.get(1);
    }

    @PutMapping("/modifystudent")
    public String modifystduent(){
        students.set(1,"vikki");
        return students.get(1);
    }
}