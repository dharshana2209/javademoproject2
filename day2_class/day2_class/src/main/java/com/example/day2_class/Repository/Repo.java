//here we load model class and using repository we map model and DB
package com.example.day2_class.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.day2_class.Model.student;
//to create repository use annotation
@Repository
public interface Repo extends JpaRepository<student, Integer> {

}