package service;
import entity.Category;
import java.util.*;
public interface CategoryService {
	List<Category> findAll();
	void create(Category category);
	void update(Category category);
	void delete(Category category);
	Category findById(int id);
	List<Category> findAllByUserId(int id);
}
