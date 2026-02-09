package com.example.Mybatis_Practice.mappers;

import com.example.Mybatis_Practice.models.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface StudentMapper {

    @Select("Select * from student")
    List<Student> getAll();

    @Select("Select * from student where id = #{id}")
    Student getById(int id);

    @Insert("Insert into student(name, branch, percentage, phone, email) values(#{name}, #{branch}, #{percentage}, #{phone}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Student student);

    @Update("Update student set name = #{name}, branch = #{branch}, percentage = #{percentage}, phone = #{phone}, email = #{email} where id = #{id}")
    void update(Student student);

    @Delete("Delete from student where id = #{id}")
    void delete(int id);

}
