package controller;

import model.Member;
import model.User;
import java.util.List;

public class LoginController {

    private List<Member> userStore;

    public LoginController(List<Member> userStore) {
        this.userStore = userStore;
    }

    /**
     * Register new user. Returns true if successful.
     */
    public boolean registerUser(UserDTO data) {
        if (data.email == null || data.email.isEmpty()) return false;
        if (data.password == null || data.password.length() < 6) return false;
        // Check duplicate
        boolean exists = userStore.stream()
            .anyMatch(u -> u.getEmail().equalsIgnoreCase(data.email));
        if (exists) return false;
        Member m = new Member(userStore.size() + 1, data.email, data.password, "Regular", null);
        userStore.add(m);
        System.out.println("Registered: " + data.email);
        return true;
    }

    /**
     * Login existing user. Returns the Member if found, null otherwise.
     */
    public Member loginUser(LoginDTO credentials) {
        if (credentials.email == null || credentials.password == null) return null;
        return userStore.stream()
            .filter(u -> u.getEmail().equalsIgnoreCase(credentials.email)
                      && u.getPassword().equals(credentials.password))
            .findFirst().orElse(null);
    }
}
