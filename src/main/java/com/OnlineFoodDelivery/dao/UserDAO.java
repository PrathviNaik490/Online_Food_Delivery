package com.OnlineFoodDelivery.dao;

import com.OnlineFoodDelivery.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User loginUser(String email, String password);

}