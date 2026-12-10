package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0].toLowerCase()}%")
    List<Category> filterCategories(String name, Sort sort);

}
