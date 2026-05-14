package com.infosys.spring_boot_one_to_one_bidirection.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_one_to_one_bidirection.entity.Person;
import com.infosys.spring_boot_one_to_one_bidirection.repository.AdharRepository;
import com.infosys.spring_boot_one_to_one_bidirection.repository.PersonRepository;
@Repository
public class PersonAdharDao {

	@Autowired
	private PersonRepository personRepository;
	
	@Autowired
    private AdharRepository adharRepository;
	
	public Person savePersonAdharDao(Person person) {
		return personRepository.save(person);
	}
	
	public Person getPersonAdharByPersonIdDao(int personId) {
		Optional<Person> optional=personRepository.findById(personId);
		if(optional.isPresent()) {
			return optional.get();
		}
		else {
			return null;
		}
	}
	// get all
	public List<Person> getAllPersonAdharDao() {
		List<Person> person=personRepository.findAll();
		return person;
	}

}
