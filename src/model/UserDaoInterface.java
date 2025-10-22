package model;

import resources.Subscription;
import resources.User;

import java.util.List;

public interface UserDaoInterface {
    int login(String email, String password);
    int register(User us);
    int checkUser(User us);
    User getUser(String email);
    List<Subscription> viewSubscription(int userId);
}
