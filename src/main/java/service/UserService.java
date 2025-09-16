package service;

import java.util.List;

import entity.User;

public interface UserService {
	List<User> findAll();
	void create(User user);
	void update(User user);
	void delete(User user);
	User findById(int id);
	User findByUserName(String userName);
}
