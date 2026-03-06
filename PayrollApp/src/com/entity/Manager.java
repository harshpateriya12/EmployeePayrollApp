package com.entity;

import com.util.PasswordUtil;

public class Manager extends UserAccount {
    public Manager(String username, String password) {
        super(username, password, "MANAGER");
    }

    @Override
    public boolean authenticate(String username, String password) {
        // Manager authentication logic
        return this.username.equals(username) && this.passwordHash.equals(PasswordUtil.hash(password));
    }
}