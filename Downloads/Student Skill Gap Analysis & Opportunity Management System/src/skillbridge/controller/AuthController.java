package skillbridge.controller;

import skillbridge.model.User;
import skillbridge.model.UserSession;
import skillbridge.service.UserService;

/**
 * Controller for Authentication logic formatting and handoff.
 */
public class AuthController {
    
    private final UserService userService;

    public AuthController() {
        this.userService = new UserService();
    }

    /**
     * Attempts to log the user in. If successful, sets the UserSession.
     * @param email User's email
     * @param password User's password
     * @throws Exception If login fails
     */
    public void login(String email, String password) throws Exception {
        User user = userService.login(email, password);
        UserSession.getInstance().login(user); // Set global session
    }

    /**
     * Attempts to register a new Student.
     */
    public void register(String name, String email, String password) throws Exception {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setRole("Student"); // Fixed role for basic requirement
        
        userService.register(user);
    }
    
    public void logout() {
        UserSession.getInstance().logout();
    }
}
