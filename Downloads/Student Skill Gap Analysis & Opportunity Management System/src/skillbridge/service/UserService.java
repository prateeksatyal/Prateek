package skillbridge.service;

import skillbridge.dao.UserDAO;
import skillbridge.model.User;

public class UserService {
    private final UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    /**
     * Authenticates the user and performs basic validation.
     * @return Logged in User object or throws exception/returns null
     */
    public User login(String email, String password) throws Exception {
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Email and password cannot be empty.");
        }
        
        User user = userDAO.authenticate(email, password);
        if (user == null) {
            throw new Exception("Invalid email or password.");
        }
        return user;
    }

    /**
     * Registers a new user with validation.
     */
    public void register(User user) throws Exception {
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (user.getEmail() == null || !user.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (user.getPassword() == null || user.getPassword().length() < 5) {
            throw new IllegalArgumentException("Password must be at least 5 characters long.");
        }

        boolean success = userDAO.register(user);
        if (!success) {
            throw new Exception("Registration failed. Email might already be in use.");
        }
    }
}
