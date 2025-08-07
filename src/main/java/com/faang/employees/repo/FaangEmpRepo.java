package com.faang.employees.repo;

import com.faang.employees.model.FaangEmployee;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface FaangEmpRepo extends MongoRepository<FaangEmployee,String> {

}
