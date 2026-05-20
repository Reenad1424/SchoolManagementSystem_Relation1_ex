package org.example.schoolmanagment_relationi_ex.Repository;


import org.example.schoolmanagment_relationi_ex.Model.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {

    Teacher findTeacherById(Integer id);

}
