//main 
//here we connected repository to the service because the data's stored in repository
package com.example.day2_class.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.day2_class.Model.student;
import com.example.day2_class.Repository.Repo;
@Service
public class studentservice {
	@Autowired
	Repo repo;

	public String addstudent(student stud) {
		repo.save(stud);
		return "Added successfully";
	}
public List<student> getstudent() {
	return repo.findAll();
}

	public String updatestudent(int id,student stud) {
        repo.save(stud);
        return "updated successfully";
}
	public String deletestudent(int id) {
		repo.deleteById(id);
		return "Deleted successfully";
		}
	/*public String updateById(int id) {
		repo.saveAll(id);
		return "updated succefully";
	}*/
	
}

