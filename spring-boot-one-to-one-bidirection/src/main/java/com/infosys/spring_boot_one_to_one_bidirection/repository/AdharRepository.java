package com.infosys.spring_boot_one_to_one_bidirection.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.infosys.spring_boot_one_to_one_bidirection.entity.Adhar;

public interface AdharRepository extends JpaRepository<Adhar, Integer> {

	
}
