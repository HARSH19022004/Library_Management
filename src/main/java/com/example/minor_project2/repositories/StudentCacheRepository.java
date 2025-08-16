package com.example.minor_project2.repositories;

import com.example.minor_project2.models.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentCacheRepository {

    @Autowired
    RedisTemplate<String,Object>redisTemplate;

    private static final String STUDENT_CACHE_KEY_PREFIX ="student::";

    public void create(Student student){
        this.redisTemplate.opsForValue().set(getCacheKey(student.getId()),student);

    }
    public Student get(Integer Id){
        return (Student)this.redisTemplate.opsForValue().get(getCacheKey(Id));
    }

    private String getCacheKey(Integer id){
        return STUDENT_CACHE_KEY_PREFIX+id;
    }

}
