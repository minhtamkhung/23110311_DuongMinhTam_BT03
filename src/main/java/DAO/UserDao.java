package DAO;

import Model.User;

public interface UserDao {
	User get(String username);
	User findByEmail(String email);
	
	void insert(User user);
	void saveToken(String email, String token);
	
	boolean checkExistEmail(String email);
	boolean checkExistUsername(String username);
	boolean checkExistPhone(String phone);
	boolean validateToken(String email, String token);
	void updatePassword(String email, String newPassword);
}
