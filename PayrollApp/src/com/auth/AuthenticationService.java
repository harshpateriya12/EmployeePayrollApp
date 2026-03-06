//For Verifying Passwords 

package com.auth;

import com.entity.*;
import java.util.*;

public class AuthenticationService {
    private Map<String, UserAccount> userDB = new HashMap<>(); 

    public void registerNewUser(UserAccount user) {
        userDB.put(user.getUsername(), user);
    }

    public Session login(String uname, String pass) {
        UserAccount user = userDB.get(uname);
        if (user != null && user.authenticate(uname, pass)) {
            System.out.println("\nLogin Successful! Role: " + user.getRole());
            return new Session(uname);
        }
        return null;
    }
}