import Models.UserModel;

import java.util.HashMap;
import java.util.Map;

// *** = (Most methods in the Models or Controller are just place holders/(for test purposes) and will be handled in detail by the logic group)

public class UserManager {
    private Map<String, UserModel> users = new HashMap<>();

    public UserManager() {
        // Default user, for testing purposes
        users.put("user", new UserModel("user", "pass", 300));
    }

    public boolean authenticateUser(String username, String password) {
        UserModel user = users.get(username);
        return user != null && user.authenticate(password);
    }

    public UserModel getUser(String username) {
        return users.get(username);
    }

    public boolean userExists(String username) {
        return users.containsKey(username);
    }

    public void createUser(String username, String password, int carbonEmission) {
        if (!users.containsKey(username)) {
            users.put(username, new UserModel(username, password, carbonEmission));
        }
    }
}
