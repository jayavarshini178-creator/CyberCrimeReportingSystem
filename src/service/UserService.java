package service;

import data.DataStore;
import model.User;
import util.IDGenerator;
import util.InputValidator;

public class UserService {
    private DataStore dataStore;

    public UserService(DataStore dataStore) {
        this.dataStore = dataStore;
    }

    public String registerUser(String name, String email, String password, String phone) {
        if (!InputValidator.isNotEmpty(name)) {
            return "Error: Name cannot be empty.";
        }
        if (!InputValidator.isValidEmail(email)) {
            return "Error: Invalid email format.";
        }
        if (dataStore.findUserByEmail(email) != null) {
            return "Error: A user with this email already exists.";
        }
        if (!InputValidator.isValidPassword(password)) {
            return "Error: Password must be at least 4 characters long.";
        }
        if (!InputValidator.isValidPhone(phone)) {
            return "Error: Invalid phone number format.";
        }

        String userId = IDGenerator.generateUserId();
        User newUser = new User(userId, name.trim(), email.trim(), password, phone.trim());
        dataStore.addUser(newUser);
        return "Success: User registered successfully! Your User ID is " + userId;
    }

    public User loginUser(String email, String password) {
        if (!InputValidator.isNotEmpty(email) || !InputValidator.isNotEmpty(password)) {
            return null;
        }
        User user = dataStore.findUserByEmail(email.trim());
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public User getUserById(String userId) {
        return dataStore.findUserById(userId);
    }
}
