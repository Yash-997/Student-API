package com.yash.JPAP01.repository;

import com.yash.JPAP01.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.*;

@Repository
/* we can also use CrudRepository with @Repository Annotation but JpaRepository is Advanced
    syntax:
    JpaRepository<EntityClassName,TypeOfPrimaryKey>
    */
public interface StudentRepository extends JpaRepository<Student,Long> {
}
