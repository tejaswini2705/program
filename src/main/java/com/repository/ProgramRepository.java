package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.ProgramEntity;

public interface ProgramRepository extends JpaRepository<ProgramEntity,Integer>{

}
