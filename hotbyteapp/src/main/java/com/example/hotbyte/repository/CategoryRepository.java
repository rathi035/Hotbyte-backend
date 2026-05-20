package com.example.hotbyte.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hotbyte.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
