package dao;

import java.util.List;

import entity.Category;

public interface CategoryDao {
	List<Category> findAll();
	void create(Category category);
	void update(Category category);
	void delete(Category category);
	Category findById(int id);
	List<Category> findAllByUserId(int id);
}
