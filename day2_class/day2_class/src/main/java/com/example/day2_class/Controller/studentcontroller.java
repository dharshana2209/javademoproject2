//connection with model and service(@annotation)
package com.example.day2_class.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



import com.example.day2_class.Model.student;
import com.example.day2_class.Service.studentservice;

@RestController
public class studentcontroller {
//to connect service and controller use this annotation
@Autowired
studentservice ser;
@PostMapping("/post")
public String addstudent(@RequestBody student stud)
{
	return ser.addstudent(stud); //object stud
}
//after create list in service then call it in this
@GetMapping
public List<student> getDetails(){
	return ser.getstudent();
}
@PutMapping("/{id}")
public String updatestudent(@PathVariable int id,@RequestBody student stud) {
	return ser.updatestudent(id,stud);
}
@DeleteMapping("/delete/{id}")
public String removestudent(@PathVariable int id) {
	return ser.deletestudent(id);
}
}
