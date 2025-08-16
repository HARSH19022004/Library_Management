package com.example.minor_project2.repositories;

import com.example.minor_project2.models.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class BookCacheRepository {

    @Autowired
    RedisTemplate<String,Object>redisTemplate;

    private static final String BOOK_CACHE_KEY_PREFIX ="book::";
    public void create(Book book){
        this.redisTemplate.opsForValue().set(getCacheKey(book.getId()),book);
    }
    public Book get(Integer Id){
        return (Book)this.redisTemplate.opsForValue().get(getCacheKey(Id));
    }

    private String getCacheKey(Integer id){
        return BOOK_CACHE_KEY_PREFIX+id;
    }
}
