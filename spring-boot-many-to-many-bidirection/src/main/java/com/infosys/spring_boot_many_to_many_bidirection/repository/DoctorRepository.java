package com.infosys.spring_boot_many_to_many_bidirection.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.infosys.spring_boot_many_to_many_bidirection.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

}
