package org.kartik.service;

import org.kartik.model.User;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class userService {

    Map<Integer, User> userDB;

    public userService(){
        userDB = new HashMap<>();
    }

    public User createUser(User userReq) {

        if (userDB.putIfAbsent(userReq.getId(), userReq) != null) {
            return null;
        }
        return userReq;
    }

    public List<User> getAllUsers(){
        ArrayList<User> userRes = new ArrayList<>();
        for (User user : userDB.values()){
            userRes.add(user);
        }
        return userRes;
    }

    public User getUserById(Integer id){

        return userDB.getOrDefault(id,null);
    }

    public void deleteAll(){
        userDB.clear();
    }

    public User deleteUserByid(int id){
        User u = userDB.remove(id);
        return u;
    }

    public User updateUser(Integer id, User updatedUser) {

        User existingUser = userDB.get(id);

        if (existingUser == null) {
            return null;
        }

        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setMobile(updatedUser.getMobile());

        return existingUser;
    }
}
