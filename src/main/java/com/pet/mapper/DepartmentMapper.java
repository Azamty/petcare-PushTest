package com.pet.mapper;

import com.pet.pojo.Department;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DepartmentMapper {

    @Select("SELECT id, dept_name as deptName FROM department ORDER BY id ASC")
    List<Department> findAll();

    @Insert("INSERT INTO department(dept_name) VALUES(#{deptName})")
    int insert(Department department);

    // 增加删除方法
    @Delete("DELETE FROM department WHERE id = #{id}")
    int deleteById(Integer id);
}
