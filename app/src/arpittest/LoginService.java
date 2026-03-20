package arpittest;

import arpittest.User;

public interface LoginService {
    boolean login(String username, String password);
    boolean register(User user);
}