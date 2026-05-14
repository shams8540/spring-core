package com.infosys.spring_boot_one_to_one_bidirection.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_one_to_one_bidirection.dao.PersonAdharDao;
import com.infosys.spring_boot_one_to_one_bidirection.entity.Person;

@RestController
public class PersonAdharController {

	@Autowired
	private PersonAdharDao dao;
	
	//
	@PostMapping(value="/savePersonAdhar")
	public Person savePersonAdharController(Person person) {
		return dao.savePersonAdharDao(person);
	}
	
	//
	@GetMapping(value="/getPersonAdhar/{personId}")
	public Person getPersonAdharByPersonIdController(@PathVariable(name="personId") int personId) {
        Person person=dao.getPersonAdharByPersonIdDao(personId);
		
		System.out.println(person);
		
		return person;
	}
	//
	@GetMapping(value="/getAllPersonAdhar")
	public List<Person> getMethodName() {
		return dao.getAllPersonAdharDao();
	}
	
}
