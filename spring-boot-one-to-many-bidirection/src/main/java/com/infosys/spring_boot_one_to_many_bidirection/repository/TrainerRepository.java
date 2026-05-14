package com.infosys.spring_boot_one_to_many_bidirection.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.infosys.spring_boot_one_to_many_bidirection.entity.Trainer;

public interface TrainerRepository extends JpaRepository<Trainer, Integer>{

}
