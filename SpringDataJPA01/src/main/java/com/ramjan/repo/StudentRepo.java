package com.ramjan.repo;

import org.springframework.data.repository.CrudRepository;

import com.ramjan.entity.Students;

public interface StudentRepo extends CrudRepository<Students, Integer> {

}
