package Service;

import Model.User;

public interface UserService {
	User login(String username, String password);
    User get(String username);
    
    void insert(User user);
    boolean register(String email, String password, String username, String
    fullname, String phone);
    boolean checkExistEmail(String email);
    boolean checkExistUsername(String username);
    boolean checkExistPhone(String phone);
    
	boolean validateToken(String email, String token);
	void updatePassword(String email, String newPassword);
	void saveToken(String email, String token);
	User findByEmail(String email);

    
}
