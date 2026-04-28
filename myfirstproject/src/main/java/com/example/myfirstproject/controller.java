package com.example.myfirstproject;
import java.util.*;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller{
    public class Student{
        public int id;
        public String name,course,email;
        public Student(int id,String name,String course,String email){
            this.id=id;
            this.name=name;
            this.course=course;
            this.email=email;
        }
        
        @Override
        public String toString() {
            return "id :" + id + " name :"+ name+ " course: "+ course + " email: "+email; 
        }
    } 
    ArrayList<Student> students = new ArrayList<>();
      public controller() {
        Student s1 = new Student(100,"Raj","ISE","raj@gmail.com");
        Student s2 = new Student(101,"Fatima","CSE","freakyfatima@gmail.com");
        Student s3 = new Student(102,"Jesus","ME","jesus@gmail.com");
        students.add(s1);
        students.add(s2);
        students.add(s3); 
    }
    @GetMapping("/students")
    public ArrayList display() {
        for(int i=0;i<students.size();i++){
            System.out.println(students.get(i));
        }
        return students;
    }

    @GetMapping("/studentsid1")
    public String studentid1() {
        //String str = students.get(0);
        return students.get(0).toString();
    }

    @GetMapping("/studentsid2")
    public String studentid2() {
        return students.get(1).toString();
    }

    @GetMapping("/studentsid3")
    public String studentid3() {
        return students.get(2).toString();
    }

    @PostMapping("/students")
    public String sendStudent() {
        Student s4 = new Student(104,"Pranav","ECE","pranav@gmail.com");
        students.add(s4);
        return "Student id 104 added " + students.get(3).toString() ;
    }

    @PutMapping("/student1")
    public String modifystduent(){
        students.get(0).name = "viki";
        return "Student 1 name changed to viki" + students.get(0).toString() ;
    }
    
    @DeleteMapping("/student1")
    public String deletestudent1(){
        students.remove(0);
        return "Student 1 data deleted";
    }
}